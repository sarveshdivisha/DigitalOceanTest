package DigitalOceanTest.dto;
import java.util.UUID;
public class JobResponse {

    private UUID jobId;

    public JobResponse(UUID jobId) {
        this.jobId = jobId;
    }

    public UUID getJobId() {
        return jobId;
    }
}