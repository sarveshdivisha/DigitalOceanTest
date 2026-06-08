package DigitalOceanTest.entity;
import java.util.UUID;
import java.time.Instant;
import DigitalOceanTest.enums.JobStatus;
public class Job implements Comparable<Job> {

    private UUID jobId;
    private String payload;
    private int priority;
    private int maxRetries;
    private int attemptCount;
    private long timeoutSeconds;
    private volatile JobStatus status;
    private String result;
    private String lastError;
    private Instant createdAt;

    public Job() {}

    public UUID getJobId() {
        return jobId;
    }

    public void setJobId(UUID jobId) {
        this.jobId = jobId;
    }

    public String getPayload() {
        return payload;
    }

    public void setPayload(String payload) {
        this.payload = payload;
    }

    public int getPriority() {
        return priority;
    }

    public void setPriority(int priority) {
        this.priority = priority;
    }

    public int getMaxRetries() {
        return maxRetries;
    }

    public void setMaxRetries(int maxRetries) {
        this.maxRetries = maxRetries;
    }

    public int getAttemptCount() {
        return attemptCount;
    }

    public void setAttemptCount(int attemptCount) {
        this.attemptCount = attemptCount;
    }

    public long getTimeoutSeconds() {
        return timeoutSeconds;
    }

    public void setTimeoutSeconds(long timeoutSeconds) {
        this.timeoutSeconds = timeoutSeconds;
    }

    public JobStatus getStatus() {
        return status;
    }

    public void setStatus(JobStatus status) {
        this.status = status;
    }

    public String getResult() {
        return result;
    }

    public void setResult(String result) {
        this.result = result;
    }

    public String getLastError() {
        return lastError;
    }

    public void setLastError(String lastError) {
        this.lastError = lastError;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Instant createdAt) {
        this.createdAt = createdAt;
    }

    @Override
    public int compareTo(Job other) {
        int priorityCompare =
                Integer.compare(other.priority, this.priority);

        if (priorityCompare != 0) {
            return priorityCompare;
        }

        return this.createdAt.compareTo(other.createdAt);
    }
}