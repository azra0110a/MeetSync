package az.itbrains.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "messages")
public class Message {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String content; // Mesajın mətni

    private LocalDateTime sentAt = LocalDateTime.now(); // Göndərilmə vaxtı

    @ManyToOne
    @JoinColumn(name = "meeting_id")
    private Meeting meeting; // Hansı görüşə aiddir

    @ManyToOne
    @JoinColumn(name = "participant_id")
    private Participant sender; // Kim yazıb (iştirakçı)

    // Getters və Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public LocalDateTime getSentAt() {
        return sentAt;
    }

    public void setSentAt(LocalDateTime sentAt) {
        this.sentAt = sentAt;
    }

    public Meeting getMeeting() {
        return meeting;
    }

    public void setMeeting(Meeting meeting) {
        this.meeting = meeting;
    }

    public Participant getSender() {
        return sender;
    }

    public void setSender(Participant sender) {
        this.sender = sender;
    }
}