package az.itbrains.controller;

import az.itbrains.model.Participant;
import az.itbrains.service.ParticipantService;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/participants")
public class ParticipantController {

    private final ParticipantService participantService;

    public ParticipantController(ParticipantService participantService) {
        this.participantService = participantService;
    }

    // Görüşə dost əlavə etmək: POST /api/participants/meeting/{meetingId}


    // Görüşdəki dostların siyahısı: GET /api/participants/meeting/{meetingId}
    @GetMapping("/meeting/{meetingId}")
    public List<Participant> getParticipantsByMeeting(@PathVariable Long meetingId) {
        return participantService.getParticipantsByMeetingId(meetingId);
    }

    // Dostun statusunu yeniləmək: PUT /api/participants/{id}
    @PutMapping("/{id}")
    public Participant updateParticipant(
            @PathVariable Long id,
            @RequestParam String status,
            @RequestParam int etaMinutes,
            @RequestParam(required = false) String note) {
        return participantService.updateParticipantStatus(id, status, etaMinutes, note);
    }

    // Dostu silmək: DELETE /api/participants/{id}
    @DeleteMapping("/{id}")
    public String deleteParticipant(@PathVariable Long id) {
        participantService.deleteParticipant(id);
        return "İştirakçı uğurla silindi.";
    }
    // Görüşün iştirakçı statusları xülasəsi: GET /api/participants/meeting/{meetingId}/summary
    @GetMapping("/meeting/{meetingId}/summary")
    public java.util.Map<String, Long> getMeetingSummary(@PathVariable Long meetingId) {
        return participantService.getMeetingParticipantsSummary(meetingId);
    }
    @PostMapping("/meeting/{meetingId}")
    public Participant addParticipant(@PathVariable Long meetingId, @Valid @RequestBody Participant participant) {
        return participantService.addParticipant(meetingId, participant);
    }
    @PatchMapping("/{id}/location")
    public ResponseEntity<Participant> updateLocation(
            @PathVariable Long id,
            @RequestParam Double latitude,
            @RequestParam Double longitude) {

        Participant updated = participantService.updateParticipantLocation(id, latitude, longitude);
        return ResponseEntity.ok(updated);
    }
}