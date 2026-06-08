package DigitalOceanTest.Service;
import java.time.Instant;
import java.util.UUID;
import DigitalOceanTest.enums.JobStatus;
import DigitalOceanTest.dto.*;
import DigitalOceanTest.entity.Job;
public class JobService {

    private final JobStore store;
    private final JobQueue queue;

    public JobService(JobStore store,
                      JobQueue queue) {

        this.store = store;
        this.queue = queue;
    }

    public UUID submit(JobRequest request) {

        Job job = new Job();

        job.setJobId(UUID.randomUUID());
        job.setPayload(request.getPayload());
        job.setPriority(request.getPriority());
        job.setMaxRetries(request.getMaxRetries());
        job.setTimeoutSeconds(request.getTimeoutSeconds());
        job.setCreatedAt(Instant.now());
        job.setStatus(JobStatus.QUEUED);

        store.save(job);

        queue.submit(job);

        return job.getJobId();
    }

    public Job get(UUID id) {

        return store.find(id)
                .orElseThrow();
    }
}