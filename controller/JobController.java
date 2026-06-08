package DigitalOceanTest.controller;
import java.util.UUID;

import DigitalOceanTest.Service.JobService;
import DigitalOceanTest.dto.*;
import DigitalOceanTest.entity.Job;
public class JobController {

    private final JobService service;

    public JobController(JobService service) {

        this.service = service;
    }

    public JobResponse submit(
            JobRequest request) {

        return new JobResponse(
                service.submit(request));
    }
    public Job get(
             UUID id) {

        return service.get(id);
    }
}