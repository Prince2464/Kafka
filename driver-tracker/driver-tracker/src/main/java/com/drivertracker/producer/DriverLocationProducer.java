package com.drivertracker.producer;

import com.drivertracker.config.KafkaConfig;
import com.drivertracker.model.DriverLocation;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Random;

@Component
public class DriverLocationProducer {

    private static final Logger log = LoggerFactory.getLogger(DriverLocationProducer.class);
    private final KafkaTemplate<String, DriverLocation> kafkaTemplate;
    private final Random random = new Random();

    // Simulated drivers starting around Chennai, India
    private final List<String> driverIds = List.of("D001", "D002", "D003", "D004");
    private final double BASE_LAT = 13.0827;
    private final double BASE_LON = 80.2707;

    public DriverLocationProducer(KafkaTemplate<String, DriverLocation> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    @Scheduled(fixedRateString = "${driver.producer.interval-ms}")
    public void sendDriverLocations() {
        for (String driverId : driverIds) {
            double lat = BASE_LAT + (random.nextDouble() - 0.5) * 0.05;
            double lon = BASE_LON + (random.nextDouble() - 0.5) * 0.05;

            DriverLocation location = new DriverLocation(driverId, lat, lon);

            // driverId as key ensures same driver always goes to same partition
            kafkaTemplate.send(KafkaConfig.TOPIC_NAME, driverId, location);
            log.info("Sent: {}", location);
        }
    }
}
