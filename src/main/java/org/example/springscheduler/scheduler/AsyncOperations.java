package org.example.springscheduler.scheduler;

import java.util.Date;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;

@Component
public class AsyncOperations {
    @Async("asyncTaskExecutor")
    public void asyncnotifyUser() throws InterruptedException {
        Thread.sleep(4000L);
        System.out.println("Notified to the user " + Thread.currentThread().getName()+" "+new Date());
    }

    @Async("asyncTaskExecutor")
    public void asyncassignVendor() throws InterruptedException {
        Thread.sleep(5000L);
        System.out.println("Assign order to vendor " + Thread.currentThread().getName()+" "+new Date());
    }

    @Async("asyncTaskExecutor")
    public void asyncpackaging() throws InterruptedException {
        Thread.sleep(2000L);
        System.out.println("Order packaging completed " + Thread.currentThread().getName()+" "+new Date());
    }


    @Async("asyncTaskExecutor")
    public void asyncassignDeliveryPartner() throws InterruptedException {
        Thread.sleep(10000L);
        System.out.println("Delivery partner assigned " + Thread.currentThread().getName()+" "+new Date());
    }
}
