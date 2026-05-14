package com.events.model;

// Topic 3: Inheritance from AbstractEvent
// Topic 6: Multiple Inheritance via interfaces (Manageable + Notifiable)
public class Event extends AbstractEvent implements Manageable, Notifiable {

    private String venue;
    private int capacity;
    private String status;
    private String organizerEmail;
    private String eventType;

    // Topic 2: Constructor Overloading
    public Event() {
        super();
        this.status = "Upcoming";
        this.eventType = "General";
    }

    public Event(String eventId, String eventName, String eventDate, String venue, int capacity, String organizerEmail, String eventType) {
        super(eventId, eventName, eventDate);
        this.venue = venue;
        this.capacity = capacity;
        this.status = "Upcoming";
        this.organizerEmail = organizerEmail;
        this.eventType = eventType;
    }

    // Topic 2: Method Overloading - display with/without prefix
    public String display() {
        return getEventId() + " | " + getEventName() + " | " + getEventDate() + " | " + venue + " | " + capacity + " | " + status;
    }

    public String display(String prefix) {
        return prefix + display();
    }

    @Override
    public String getEventType() { return eventType; }

    @Override
    public String getStatus() { return status; }

    @Override
    public void setStatus(String status) { this.status = status; }

    @Override
    public String getOrganizerEmail() { return organizerEmail; }

    @Override
    public void setOrganizerEmail(String email) { this.organizerEmail = email; }

    public String getVenue() { return venue; }
    public void setVenue(String venue) { this.venue = venue; }

    public int getCapacity() { return capacity; }
    public void setCapacity(int capacity) { this.capacity = capacity; }

    public void setEventType(String eventType) { this.eventType = eventType; }

    @Override
    public String toCSV() {
        // Topic 8: String operations
        StringBuilder sb = new StringBuilder();
        sb.append(getEventId()).append(",")
          .append(getEventName().replace(",", ";")).append(",")
          .append(getEventDate()).append(",")
          .append(venue.replace(",", ";")).append(",")
          .append(capacity).append(",")
          .append(status).append(",")
          .append(organizerEmail).append(",")
          .append(eventType);
        return sb.toString();
    }

    public static Event fromCSV(String csv) {
        // Topic 8: String operations - split, trim
        String[] parts = csv.split(",");
        if (parts.length < 8) return null;
        try {
            Event e = new Event();
            e.setEventId(parts[0].trim());
            e.setEventName(parts[1].trim());
            e.setEventDate(parts[2].trim());
            e.setVenue(parts[3].trim());
            e.setCapacity(Integer.parseInt(parts[4].trim()));
            e.setStatus(parts[5].trim());
            e.setOrganizerEmail(parts[6].trim());
            e.setEventType(parts[7].trim());
            return e;
        } catch (NumberFormatException ex) {
            // invalid capacity value in CSV data
            return null;
        }
    }
}
