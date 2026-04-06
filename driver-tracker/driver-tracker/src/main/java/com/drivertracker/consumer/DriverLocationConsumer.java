package com.drivertracker.consumer;

import com.drivertracker.model.DriverLocation;
import com.drivertracker.service.DriverLocationService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Component;

@Component
public class DriverLocationConsumer {

    private static final Logger log = LoggerFactory.getLogger(DriverLocationConsumer.class);

    private final DriverLocationService locationService;
    private final SimpMessagingTemplate messagingTemplate;

    public DriverLocationConsumer(DriverLocationService locationService,
                                   SimpMessagingTemplate messagingTemplate) {
        this.locationService = locationService;
        this.messagingTemplate = messagingTemplate;
    }

    @KafkaListener(topics = "driver-location", groupId = "driver-tracker-group")
    public void consume(DriverLocation location) {
        log.info("Received: {}", location);

        // 1. Persist latest location in memory
        locationService.updateLocation(location);

        // 2. Broadcast to all WebSocket subscribers
        messagingTemplate.convertAndSend("/topic/locations", location);
    }
}
