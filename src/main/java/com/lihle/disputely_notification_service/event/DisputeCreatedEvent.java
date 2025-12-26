package com.lihle.disputely_notification_service.event;

import lombok.Data;

import java.io.Serializable;

@Data
public class DisputeCreatedEvent implements Serializable {

    private String transactionReference;
    private String accountNumber;
    private String reason;
    private String status;

    public DisputeCreatedEvent() {}

    public DisputeCreatedEvent(String transactionReference, String accountNumber, String reason, String status) {
        this.transactionReference = transactionReference;
        this.accountNumber = accountNumber;
        this.reason = reason;
        this.status = status;
    }
}
