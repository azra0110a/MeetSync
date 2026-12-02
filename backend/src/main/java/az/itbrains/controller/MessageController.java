package az.itbrains.controller;

import az.itbrains.model.Message;
import az.itbrains.service.MessageService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/messages")
public class MessageController {

    private final MessageService messageService;

    public MessageController(MessageService messageService) {
        this.messageService = messageService;
    }

    // Mesaj göndərmək endpoint-i
    // URL nümunəsi: POST /api/messages/meeting/1/participant/1
    @PostMapping("/meeting/{meetingId}/participant/{participantId}")
    public ResponseEntity<Message> sendMessage(
            @PathVariable Long meetingId,
            @PathVariable Long participantId,
            @RequestBody Message message) {

        Message savedMessage = messageService.sendMessage(meetingId, participantId, message);
        return new ResponseEntity<>(savedMessage, HttpStatus.CREATED);
    }

    // Görüşün bütün mesajlarını çəkmək endpoint-i
    // URL nümunəsi: GET /api/messages/meeting/1
    @GetMapping("/meeting/{meetingId}")
    public ResponseEntity<List<Message>> getMessagesByMeeting(@PathVariable Long meetingId) {
        List<Message> messages = messageService.getMessagesByMeeting(meetingId);
        return ResponseEntity.ok(messages);
    }
}