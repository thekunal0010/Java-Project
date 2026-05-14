package com.events.service;

import com.events.model.Event;
import com.events.exception.EventException;
import com.events.util.FileUtil;
import com.events.util.Pair;

import java.util.ArrayList;
import java.util.List;

// Topic 4: Package - service package
public class EventService {

    private String dataFilePath;
    private List<Event> events;

    public EventService(String dataFilePath) {
        this.dataFilePath = dataFilePath;
        this.events = new ArrayList<>();
        loadEvents();
    }

    private void loadEvents() {
        try {
            events = FileUtil.readEvents(dataFilePath);
        } catch (EventException e) {
            events = new ArrayList<>();
        }
    }

    public List<Event> getAllEvents() {
        return events;
    }

    public void addEvent(Event event) throws EventException {
        // Topic 7 & 8: Validation with user-defined exception + String ops
        if (event.getEventName() == null || event.getEventName().trim().isEmpty()) {
            throw new EventException("Event name cannot be empty.", 400);
        }
        if (event.getEventDate() == null || event.getEventDate().trim().isEmpty()) {
            throw new EventException("Event date cannot be empty.", 400);
        }
        if (event.getCapacity() <= 0) {
            throw new EventException("Capacity must be greater than 0.", 400);
        }

        // Generate ID
        String id = "EVT" + String.format("%03d", events.size() + 1);
        event.setEventId(id);

        events.add(event);

        // Topic 10: Runnable Thread for async file save
        Runnable saveTask = new Runnable() {
            @Override
            public void run() {
                try {
                    FileUtil.writeEvents(dataFilePath, events);
                } catch (EventException ex) {
                    System.err.println("Save error: " + ex.getMessage());
                }
            }
        };
        Thread saveThread = new Thread(saveTask);
        saveThread.start();
        try { saveThread.join(); } catch (InterruptedException ignored) {}
    }

    public boolean deleteEvent(String eventId) throws EventException {
        if (eventId == null || eventId.trim().isEmpty()) {
            throw new EventException("Event ID cannot be empty.", 400);
        }
        boolean removed = events.removeIf(e -> e.getEventId().equals(eventId));
        if (removed) {
            FileUtil.writeEvents(dataFilePath, events);
        }
        return removed;
    }

    public Event findById(String eventId) {
        for (Event e : events) {
            if (e.getEventId().equals(eventId)) return e;
        }
        return null;
    }

    // Topic 9: Generic Pair usage - returns count pair
    public Pair<String, Integer> getEventCount() {
        return new Pair<>("Total Events", events.size());
    }

    // Topic 8: String search
    public List<Event> searchEvents(String keyword) {
        List<Event> result = new ArrayList<>();
        String lower = keyword.toLowerCase();
        for (Event e : events) {
            if (e.getEventName().toLowerCase().contains(lower) ||
                e.getVenue().toLowerCase().contains(lower) ||
                e.getEventType().toLowerCase().contains(lower)) {
                result.add(e);
            }
        }
        return result;
    }

    public void updateStatus(String eventId, String status) throws EventException {
        Event e = findById(eventId);
        if (e == null) throw new EventException("Event not found: " + eventId, 404);
        e.setStatus(status);
        FileUtil.writeEvents(dataFilePath, events);
    }
}
