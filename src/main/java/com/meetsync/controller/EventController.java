package com.example.meetsync.controller;

import com.example.meetsync.model.Event;
import com.example.meetsync.repository.EventRepository;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/api/events")
public class EventController {

    private final EventRepository eventRepository;

    public EventController(EventRepository eventRepository) {
        this.eventRepository = eventRepository;
    }

    @PostMapping("/create")
    public Map<String, String> createEvent(@RequestBody Map<String, String> payload) {
        String title = payload.get("title");
        String code = UUID.randomUUID().toString().substring(0, 6).toUpperCase();

        Event event = new Event();
        event.setTitle(title);
        event.setInviteCode(code);
        eventRepository.save(event);

        Map<String, String> response = new HashMap<>();
        response.put("message", "Tədbir yaradıldı!");
        response.put("title", title);
        response.put("inviteCode", code);
        return response;
    }

    @GetMapping("/join/{code}")
    public Map<String, String> joinEvent(@PathVariable String code) {
        Map<String, String> response = new HashMap<>();
        Optional<Event> eventOpt = eventRepository.findByInviteCode(code.toUpperCase());

        if (eventOpt.isPresent()) {
            response.put("status", "success");
            response.put("title", eventOpt.get().getTitle());
        } else {
            response.put("status", "error");
            response.put("message", "Belə bir dəvət kodu tapılmadı!");
        }
        return response;
    }
}