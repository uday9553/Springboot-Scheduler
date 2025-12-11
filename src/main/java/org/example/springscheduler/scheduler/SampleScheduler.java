package org.example.springscheduler.scheduler;

import java.util.Date;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Async;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class SampleScheduler {

    private final AsyncOperations  asyncOperations;

    @Autowired
    SampleScheduler(AsyncOperations asyncOperations) {
        this.asyncOperations = asyncOperations;
    }

    @Scheduled(fixedDelay = 20000) // in milliseconds
    public void fixedRateTaskWithAsync() throws InterruptedException {
        System.out.println("Fixed Rate Task started at: " + " "+new Date());
        asyncOperations.asyncnotifyUser();
        asyncOperations.asyncassignVendor();
        asyncOperations.asyncpackaging();
        asyncOperations.asyncassignDeliveryPartner();
        System.out.println("Fixed Rate Task completed at: " + " "+new Date());
    }



}
