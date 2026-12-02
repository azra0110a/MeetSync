package az.itbrains.service;

import az.itbrains.model.Event;
import az.itbrains.model.Meeting;
import az.itbrains.repository.EventRepository;
import az.itbrains.repository.MeetingRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EventService {

    private final EventRepository eventRepository;
    private final MeetingRepository meetingRepository;

    public EventService(EventRepository eventRepository, MeetingRepository meetingRepository) {
        this.eventRepository = eventRepository;
        this.meetingRepository = meetingRepository;
    }

    // Görüşə tədbir/məkan məlumatı əlavə etmək
    public Event addEventToMeeting(Long meetingId, Event event) {
        Meeting meeting = meetingRepository.findById(meetingId)
                .orElseThrow(() -> new RuntimeException("Görüş tapılmadı, ID: " + meetingId));
        event.setMeeting(meeting);
        return eventRepository.save(event);
    }

    // Konkret görüşə aid tədbirlərin siyahısı
    public List<Event> getEventsByMeetingId(Long meetingId) {
        if (!meetingRepository.existsById(meetingId)) {
            throw new RuntimeException("Görüş tapılmadı, ID: " + meetingId);
        }
        return eventRepository.findByMeetingId(meetingId);
    }

    // Tədbiri silmək
    public void deleteEvent(Long id) {
        if (!eventRepository.existsById(id)) {
            throw new RuntimeException("Tədbir tapılmadı, ID: " + id);
        }
        eventRepository.deleteById(id);
    }
}