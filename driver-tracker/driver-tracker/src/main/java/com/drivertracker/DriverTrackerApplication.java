package com.drivertracker;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class DriverTrackerApplication {
    public static void main(String[] args) {
        SpringApplication.run(DriverTrackerApplication.class, args);
    }
}
