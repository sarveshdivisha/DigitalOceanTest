package DigitalOceanTest;
import java.util.UUID;
import DigitalOceanTest.enums.JobStatus;
import DigitalOceanTest.dto.*;
import DigitalOceanTest.entity.Job;
import DigitalOceanTest.Service.*;
public class JobMain {

    public static void main(String[] args) throws Exception {

        JobQueue queue = new JobQueue();
        InMemoryJobStore store = new InMemoryJobStore();
        JobHandler handler = new JobHandler();

        WorkerManager manager =
                new WorkerManager(queue, store, handler);

        manager.start();

        JobService service =
                new JobService(store, queue);
        JobRequest req = new JobRequest();
        req.setPayload("success");

        UUID id = service.submit(req);

        Thread.sleep(3000);

        Job job = service.get(id);

        assert job.getStatus() == JobStatus.SUCCEEDED;

        System.out.println("TEST PASSED");
    }
}
