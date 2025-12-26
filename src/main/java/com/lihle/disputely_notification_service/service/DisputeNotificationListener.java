package com.lihle.disputely_notification_service.service;

import com.lihle.disputely_notification_service.event.DisputeCreatedEvent;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class DisputeNotificationListener {

    @KafkaListener(topics = "dispute-events", groupId = "notification-group")
    public void handleDisputeCreated(DisputeCreatedEvent event) {

        String message = "Your transaction " + event.getTransactionReference() +
                " has been disputed. Reason: " + event.getReason();

        // Here we will call email, SMS, push notification logic
        log.info("Notify customer for account {}: {}", event.getAccountNumber(), message);

    }
}
