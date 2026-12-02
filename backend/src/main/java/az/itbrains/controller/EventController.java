package az.itbrains.controller;

import az.itbrains.model.Event;
import az.itbrains.service.EventService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/events")
public class EventController {

    private final EventService eventService;

    public EventController(EventService eventService) {
        this.eventService = eventService;
    }

    // Görüşə tədbir əlavə etmək: POST /api/events/meeting/{meetingId}
    @PostMapping("/meeting/{meetingId}")
    public Event addEvent(@PathVariable Long meetingId, @RequestBody Event event) {
        return eventService.addEventToMeeting(meetingId, event);
    }

    // Görüşün tədbirlərini gətirmək: GET /api/events/meeting/{meetingId}
    @GetMapping("/meeting/{meetingId}")
    public List<Event> getEventsByMeeting(@PathVariable Long meetingId) {
        return eventService.getEventsByMeetingId(meetingId);
    }

    // Tədbiri silmək: DELETE /api/events/{id}
    @DeleteMapping("/{id}")
    public String deleteEvent(@PathVariable Long id) {
        eventService.deleteEvent(id);
        return "Tədbir uğurla silindi.";
    }
}