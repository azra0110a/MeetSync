package az.itbrains.service;

import az.itbrains.model.Meeting;
import az.itbrains.model.Message;
import az.itbrains.model.Participant;
import az.itbrains.repository.MeetingRepository;
import az.itbrains.repository.MessageRepository;
import az.itbrains.repository.ParticipantRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class MessageService {

    private final MessageRepository messageRepository;
    private final MeetingRepository meetingRepository;
    private final ParticipantRepository participantRepository;

    public MessageService(MessageRepository messageRepository,
                          MeetingRepository meetingRepository,
                          ParticipantRepository participantRepository) {
        this.messageRepository = messageRepository;
        this.meetingRepository = meetingRepository;
        this.participantRepository = participantRepository;
    }

    // Mesaj göndərmək
    public Message sendMessage(Long meetingId, Long participantId, Message messageRequest) {
        Meeting meeting = meetingRepository.findById(meetingId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Görüş tapılmadı!"));

        Participant sender = participantRepository.findById(participantId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "İştirakçı tapılmadı!"));

        messageRequest.setMeeting(meeting);
        messageRequest.setSender(sender);

        return messageRepository.save(messageRequest);
    }

    // Konkret görüşün mesajlarını əldə etmək
    public List<Message> getMessagesByMeeting(Long meetingId) {
        if (!meetingRepository.existsById(meetingId)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Görüş tapılmadı!");
        }
        return messageRepository.findByMeetingIdOrderBySentAtAsc(meetingId);
    }
}