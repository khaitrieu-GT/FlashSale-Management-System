package com.mycompany.flashsalemanager_oop;

import java.time.LocalDateTime;
import java.util.ArrayList;

public class FlashSaleEvent {

    public enum Status {
        UPCOMING, ACTIVE, ENDED
    }

    private String eventId;
    private String eventName;
    private LocalDateTime startTime;
    private LocalDateTime endTime;
    private Status status;
    private ArrayList<FlashSaleItem> items;

    public FlashSaleEvent(String eventId, String eventName, LocalDateTime startTime, LocalDateTime endTime, Status status) {
        this.eventId = eventId;
        this.eventName = eventName;
        this.startTime = startTime;
        this.endTime = endTime;
        this.status = status;
        this.items = new ArrayList<>();
    }

    // Getter
    public String getEventId() {
        return this.eventId;
    }

    public String getEventName() {
        return this.eventName;
    }

    public LocalDateTime getStartTime() {
        return this.startTime;
    }

    public LocalDateTime getEndTime() {
        return this.endTime;
    }

    public Status getStatus() {
        return this.status;
    }

    public ArrayList<FlashSaleItem> getItems() {
        return this.items;
    }

    // Setter
    public void setStatus(Status status) {
        this.status = status;
    }
}