package com.smartevent.event_manager.service;

import com.smartevent.event_manager.model.Event;
import com.smartevent.event_manager.repository.EventRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EventService {

    @Autowired
    private EventRepository eventRepository;

    // Save a new event
    public Event saveEvent(Event event) {
        return eventRepository.save(event);
    }

    // Get all events
    public List<Event> getAllEvents() {
        return eventRepository.findAll();
    }
    public void deleteEvent(Long id) {
        eventRepository.deleteById(id);
    }
}