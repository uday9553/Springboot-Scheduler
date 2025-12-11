package org.example.springscheduler;

import java.util.Date;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.Async;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.scheduling.annotation.Scheduled;

@SpringBootApplication
@EnableScheduling
public class SpringSchedulerApplication {

    public static void main(String[] args) {
        SpringApplication.run(SpringSchedulerApplication.class, args);
    }

    // Executes every 1 minute
//    @Scheduled(cron = "0 0 */6 * * *")
//    public void performTask() {
//        System.out.println("Scheduled task executes for every 10 seconds");
//    }
//
//    // Example 1: Fixed Rate (executes every 5 seconds, regardless of previous task completion)
//    @Scheduled(fixedRate = 5000) // in milliseconds
//    public void fixedRateTask() {
//        System.out.println("Fixed Rate Task executed at: " + System.currentTimeMillis());
//    }
//
//    // Example 2: Fixed Delay (executes 5 seconds after the previous task finishes)
//    @Scheduled(fixedDelay = 5000) // in milliseconds
//    public void fixedDelayTask() {
//        System.out.println("Fixed Delay Task executed at: " + System.currentTimeMillis());
//    }
//
//    // Example 3: Initial Delay and Fixed Rate
//    @Scheduled(initialDelay = 1000, fixedRate = 2000)
//    public void initialDelayFixedRateTask() {
//        System.out.println("Initial Delay & Fixed Rate Task executed at: " + System.currentTimeMillis());
//    }



}
