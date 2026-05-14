package com.events.model;

// Topic 5: Abstract class
public abstract class AbstractEvent {
    private String eventId;
    private String eventName;
    private String eventDate;

    // Topic 2: Constructor Overloading
    public AbstractEvent() {
        this.eventId = "";
        this.eventName = "";
        this.eventDate = "";
    }

    public AbstractEvent(String eventId, String eventName, String eventDate) {
        this.eventId = eventId;
        this.eventName = eventName;
        this.eventDate = eventDate;
    }

    public String getEventId() { return eventId; }
    public void setEventId(String eventId) { this.eventId = eventId; }

    public String getEventName() { return eventName; }
    public void setEventName(String eventName) { this.eventName = eventName; }

    public String getEventDate() { return eventDate; }
    public void setEventDate(String eventDate) { this.eventDate = eventDate; }

    // Abstract method
    public abstract String getEventType();

    public abstract String toCSV();
}
