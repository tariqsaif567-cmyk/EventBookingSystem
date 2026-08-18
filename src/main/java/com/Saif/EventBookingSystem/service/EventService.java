package com.Saif.EventBookingSystem.service;

import com.Saif.EventBookingSystem.entity.Event;
import com.Saif.EventBookingSystem.exception.EventDoesNotExistException;
import com.Saif.EventBookingSystem.repository.EventRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class EventService {

    private final EventRepository repository;

    public EventService(EventRepository repository) {
        this.repository = repository;
    }

    public ResponseEntity<Event> addEvent(Event event) {

        LocalDateTime now = LocalDateTime.now();

        event.setCreatedAt(now);
        event.setUpdatedAt(now);

        Event saved = repository.save(event);

        return new ResponseEntity<>(saved, HttpStatus.CREATED);

    }

    public ResponseEntity<Void> deleteEvent(Long id) {

        if (!repository.existsById(id)) {
            throw new EventDoesNotExistException("No Event with id " + id + " exists");
        }

        repository.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    public List<Event> getAllEvents() {

        List<Event> allEvents = repository.findAll();

        return allEvents;
    }
}
