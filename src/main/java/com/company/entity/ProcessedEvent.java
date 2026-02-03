package com.company.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity

public class ProcessedEvent {

    @Id
    private UUID eventId;
    private LocalDateTime processedAt;

    public ProcessedEvent(UUID eventId) {
        this.eventId = eventId;
        this.processedAt = LocalDateTime.now();
    }
    public ProcessedEvent() {
        this.processedAt = LocalDateTime.now();
    }

    public void setEventId(UUID eventId){
        this.eventId = eventId;
    }

    public UUID getEventId(){
        return this.eventId;
    }

    public LocalDateTime getProcessedAt(){
        return this.processedAt;
    }

    public void setProcessedAt(LocalDateTime processedAt){
        this.processedAt = processedAt;
    }
}