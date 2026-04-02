package com.smartevent.event_manager.repository;

import com.smartevent.event_manager.model.Event;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EventRepository extends JpaRepository<Event, Long> {
    // This allows you to perform CRUD (Create, Read, Update, Delete)
    // operations on the 'events' table automatically!
}