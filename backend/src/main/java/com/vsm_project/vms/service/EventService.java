package com.vsm_project.vms.service;

import com.vsm_project.vms.model.Event;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class EventService {
    private final List<Event> events = new ArrayList<>();
    private Long nextId = 1L;  // <-- add this

    public List<Event> getAllEvents() {
        return events;
    }

    public Optional<Event> getEventById(Long id) {
        return events.stream().filter(e -> e.getId().equals(id)).findFirst();
    }

    public Event saveEvent(Event event) {
        event.setId(nextId++);  // <-- assign unique ID
        events.add(event);
        return event;
    }

    public Event updateEvent(Long id, Event updatedEvent) {
        Optional<Event> existing = getEventById(id);
        if (existing.isPresent()) {
            Event e = existing.get();
            e.setEventName(updatedEvent.getEventName());
            e.setEventDate(updatedEvent.getEventDate());
            e.setLocation(updatedEvent.getLocation());
            return e;
        } else {
            throw new RuntimeException("Event not found with id " + id);
        }
    }

    public void deleteEvent(Long id) {
        events.removeIf(e -> e.getId().equals(id));
    }
}
