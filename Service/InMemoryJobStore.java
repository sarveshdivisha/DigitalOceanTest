package DigitalOceanTest.Service;
import java.util.concurrent.ConcurrentHashMap;
import java.util.*;
import java.util.UUID;
import DigitalOceanTest.entity.Job;
public class InMemoryJobStore implements JobStore {

    private final ConcurrentHashMap<UUID, Job> jobs =
            new ConcurrentHashMap<>();

    @Override
    public void save(Job job) {
        jobs.put(job.getJobId(), job);
    }

    @Override
    public Optional<Job> find(UUID id) {
        return Optional.ofNullable(jobs.get(id));
    }

    @Override
    public Collection<Job> findAll() {
        return jobs.values();
    }
}