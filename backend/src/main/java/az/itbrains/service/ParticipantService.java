package az.itbrains.service;

import az.itbrains.model.Meeting;
import az.itbrains.model.Participant;
import az.itbrains.repository.MeetingRepository;
import az.itbrains.repository.ParticipantRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class ParticipantService {

    private final ParticipantRepository participantRepository;
    private final MeetingRepository meetingRepository;

    public ParticipantService(ParticipantRepository participantRepository, MeetingRepository meetingRepository) {
        this.participantRepository = participantRepository;
        this.meetingRepository = meetingRepository;
    }

    // Görüşə yeni dost (iştirakçı) əlavə etmək
    public Participant addParticipant(Long meetingId, Participant participant) {
        Meeting meeting = meetingRepository.findById(meetingId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Görüş tapılmadı, ID: " + meetingId));
        participant.setMeeting(meeting);
        return participantRepository.save(participant);
    }

    // Konkret görüşə aid bütün dostların siyahısı
    public List<Participant> getParticipantsByMeetingId(Long meetingId) {
        if (!meetingRepository.existsById(meetingId)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Görüş tapılmadı, ID: " + meetingId);
        }
        return participantRepository.findByMeetingId(meetingId);
    }

    // İştirakçını silmək
    public void deleteParticipant(Long id) {
        if (!participantRepository.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Silinəcək iştirakçı tapılmadı, ID: " + id);
        }
        participantRepository.deleteById(id);
    }

    // Qeyd sözünə görə iştirakçıları axtarmaq
    public List<Participant> searchParticipantsByNote(String keyword) {
        return participantRepository.findByNoteContainingIgnoreCase(keyword);
    }

    // Görüş üzrə iştirakçıların status xülasəsini hazırlamaq
    public Map<String, Long> getMeetingParticipantsSummary(Long meetingId) {
        List<Participant> participants = getParticipantsByMeetingId(meetingId);

        long notStartedCount = participants.stream()
                .filter(p -> "NOT_STARTED".equalsIgnoreCase(p.getStatus()))
                .count();

        long onTheWayCount = participants.stream()
                .filter(p -> "ON_THE_WAY".equalsIgnoreCase(p.getStatus()))
                .count();

        long arrivedCount = participants.stream()
                .filter(p -> "ARRIVED".equalsIgnoreCase(p.getStatus()))
                .count();

        Map<String, Long> summary = new HashMap<>();
        summary.put("Hələ evdən çıxmayıb (NOT_STARTED)", notStartedCount);
        summary.put("Yoldadır (ON_THE_WAY)", onTheWayCount);
        summary.put("Çatıb (ARRIVED)", arrivedCount);
        summary.put("Ümumi iştirakçı sayı", (long) participants.size());

        return summary;
    }

    // İştirakçı statusunu yeniləmək
    public Participant updateParticipantStatus(Long id, String status, int etaMinutes, String note) {
        Participant participant = participantRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "İştirakçı tapılmadı!"));

        participant.setStatus(status);
        participant.setEtaMinutes(etaMinutes);
        if (note != null) {
            participant.setNote(note);
        }

        return participantRepository.save(participant);
    }
    // İştirakçının canlı koordinatlarını yeniləmək
    public Participant updateParticipantLocation(Long id, Double latitude, Double longitude) {
        Participant participant = participantRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "İştirakçı tapılmadı, ID: " + id));

        participant.setLatitude(latitude);
        participant.setLongitude(longitude);

        return participantRepository.save(participant);
    }
}