package com.Saif.EventBookingSystem.controller;

import com.Saif.EventBookingSystem.entity.Event;
import com.Saif.EventBookingSystem.service.EventService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/events")
public class EventController {

    private final EventService service;

    public EventController(EventService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<Event> addEvent(
            @Valid @RequestBody Event event){

        return service.addEvent(event);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteEvent(@PathVariable Long id){
        return service.deleteEvent(id);
    }

    @GetMapping
    public List<Event> getAllEvents(){

        return service.getAllEvents();
    }


}
