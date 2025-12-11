package org.example.springscheduler.resource;

import org.example.springscheduler.scheduler.SampleScheduler;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class SchedulerResource {

    private final SampleScheduler scheduler;

    @Autowired
    public SchedulerResource(SampleScheduler scheduler) {
        this.scheduler = scheduler;
    }
    @GetMapping
    public String scheduler() throws InterruptedException {
        scheduler.fixedRateTaskWithAsync();
        return "Hello World";
    }
}
