package DigitalOceanTest.Service;
import java.util.concurrent.*;
import DigitalOceanTest.entity.Job;
import DigitalOceanTest.enums.JobStatus;
public class WorkerManager {

    private final JobQueue queue;
    private final JobHandler handler;

    private final ExecutorService workers =
            Executors.newFixedThreadPool(4);

    private final ExecutorService executor =
            Executors.newCachedThreadPool();

    private final ScheduledExecutorService scheduler =
            Executors.newScheduledThreadPool(2);

    public WorkerManager(JobQueue queue,
                         JobStore store,
                         JobHandler handler) {

        this.queue = queue;
        this.handler = handler;
    }

    public void start() {

        for (int i = 0; i < 4; i++) {

            workers.submit(() -> {

                while (true) {

                    try {

                        Job job = queue.take();

                        process(job);

                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            });
        }
    }

    private void process(Job job) {

        job.setStatus(JobStatus.RUNNING);

        Future<String> future =
                executor.submit(
                        () -> handler.execute(job.getPayload()));

        try {

            String result =
                    future.get(
                            job.getTimeoutSeconds(),
                            TimeUnit.SECONDS);

            job.setResult(result);
            job.setStatus(JobStatus.SUCCEEDED);

        } catch (Exception ex) {

            retryOrDeadLetter(job, ex);
        }
    }

    private void retryOrDeadLetter(Job job,
                                   Exception ex) {

        job.setAttemptCount(
                job.getAttemptCount() + 1);

        job.setLastError(ex.getMessage());

        if (job.getAttemptCount()
                > job.getMaxRetries()) {

            job.setStatus(JobStatus.DEAD_LETTERED);

            return;
        }

        job.setStatus(JobStatus.QUEUED);

        long delay =
                (long)Math.pow(
                        2,
                        job.getAttemptCount());

        scheduler.schedule(
                () -> queue.submit(job),
                delay,
                TimeUnit.SECONDS);
    }
}