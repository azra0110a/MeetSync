package az.itbrains.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import java.util.List;

@Entity
@Table(name = "meetings")
public class Meeting {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Görüş başlığı boş ola bilməz!") // 2. BU ANNOTASİYANI ƏLAVƏ EDİRSƏN
    private String title;

    @NotBlank(message = "Dəvət kodu boş ola bilməz!") // 3. BU ANNOTASİYANI ƏLAVƏ EDİRSƏN
    private String inviteCode;

    // Qalan hissələr eynilə qalır:
    private String category;  // Məsələn: Kafe, Kinoteatr, Dərs
    private String password;  // Görüşü silmək və ya dəyişmək üçün admin parolu

    @OneToMany(mappedBy = "meeting", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Event> events;

    @OneToMany(mappedBy = "meeting", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Participant> participants; // Görüşdəki dostlar siyahısı

    public Meeting() {
    }

    // Getters and Setters (Hamısı yerində qalır)
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getInviteCode() {
        return inviteCode;
    }

    public void setInviteCode(String inviteCode) {
        this.inviteCode = inviteCode;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public List<Event> getEvents() {
        return events;
    }

    public void setEvents(List<Event> events) {
        this.events = events;
    }

    public List<Participant> getParticipants() {
        return participants;
    }

    public void setParticipants(List<Participant> participants) {
        this.participants = participants;
    }
}