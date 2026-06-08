package DigitalOceanTest.Service;
import java.util.*;
import java.util.UUID;
import DigitalOceanTest.entity.Job;
public interface JobStore {

    void save(Job job);

    Optional<Job> find(UUID id);

    Collection<Job> findAll();
}