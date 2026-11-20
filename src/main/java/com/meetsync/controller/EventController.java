package com.meetsync.controller;

import com.meetsync.model.Event;
import com.meetsync.repository.EventRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/events")
@CrossOrigin(origins = "*")
public class EventController {

    @Autowired
    private EventRepository eventRepository;

    // 1. Hamısına baxmaq (Read)
    @GetMapping
    public List<Event> getAllEvents() {
        return eventRepository.findAll();
    }

    // 2. Yeni tədbir əlavə etmək (Create)
    @PostMapping
    public Event createEvent(@RequestBody Event event) {
        return eventRepository.save(event);
    }

    // 3. Tədbiri yeniləmək (Update)
    @PutMapping("/{id}")
    public Event updateEvent(@PathVariable Long id, @RequestBody Event eventDetails) {
        Event event = eventRepository.findById(id).orElseThrow(() -> new RuntimeException("Tədbir tapılmadı!"));
        event.setTitle(eventDetails.getTitle());
        event.setEventCode(eventDetails.getEventCode());
        event.setDescription(eventDetails.getDescription());
        event.setLocationName(eventDetails.getLocationName());
        event.setEventDate(eventDetails.getEventDate());
        return eventRepository.save(event);
    }

    // 4. Tədbiri silmək (Delete)
    @DeleteMapping("/{id}")
    public void deleteEvent(@PathVariable Long id) {
        eventRepository.deleteById(id);
    }
}