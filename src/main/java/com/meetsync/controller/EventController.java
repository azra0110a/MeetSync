package com.example.meetsync.controller; // Öz paket adını yuxarıdan yoxlayıb düzəldə bilərsən

import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/api/events")
public class EventController {

    private final Map<String, String> events = new HashMap<>();

    @PostMapping("/create")
    public Map<String, String> createEvent(@RequestBody Map<String, String> payload) {
        String title = payload.get("title");
        String code = UUID.randomUUID().toString().substring(0, 6).toUpperCase();
        events.put(code, title);

        Map<String, String> response = new HashMap<>();
        response.put("message", "Tədbir yaradıldı!");
        response.put("title", title);
        response.put("inviteCode", code);
        return response;
    }

    @GetMapping("/join/{code}")
    public Map<String, String> joinEvent(@PathVariable String code) {
        Map<String, String> response = new HashMap<>();
        if (events.containsKey(code.toUpperCase())) {
            response.put("status", "success");
            response.put("title", events.get(code.toUpperCase()));
        } else {
            response.put("status", "error");
            response.put("message", "Belə bir dəvət kodu tapılmadı!");
        }
        return response;
    }
}