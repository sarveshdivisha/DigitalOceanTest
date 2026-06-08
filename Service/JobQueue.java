package DigitalOceanTest.Service;
import java.util.concurrent.PriorityBlockingQueue;
import DigitalOceanTest.entity.Job;
public class JobQueue {

    private final PriorityBlockingQueue<Job> queue =
            new PriorityBlockingQueue<>();

    public void submit(Job job) {
        queue.offer(job);
    }

    public Job take() throws InterruptedException {
        return queue.take();
    }

    public int depth() {
        return queue.size();
    }

    public void clear() {
        queue.clear();
    }
}