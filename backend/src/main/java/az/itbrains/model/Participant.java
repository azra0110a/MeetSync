package az.itbrains.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank; // 1. BU İMPORTU ƏLAVƏ EDİRSƏN

@Entity
@Table(name = "participants")
public class Participant {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "İştirakçının adı boş ola bilməz!") // 2. BU ANNOTASİYANI ƏLAVƏ EDİRSƏN
    private String name;           // Dostun adı

    private String status;         // NOT_STARTED, ON_THE_WAY, ARRIVED
    private int etaMinutes;        // Çatmasına qalan təxmini dəqiqə (ETA)
    private String note;           // Qısa mesaj (məs: "Mən gecikəcəm")

    @ManyToOne
    @JoinColumn(name = "meeting_id", nullable = false)
    private Meeting meeting;

    private Double latitude;   // En dairəsi
    private Double longitude;  // Uzunluq dairəsi


    public Double getLatitude() {
        return latitude;
    }

    public void setLatitude(Double latitude) {
        this.latitude = latitude;
    }

    public Double getLongitude() {
        return longitude;
    }

    public void setLongitude(Double longitude) {
        this.longitude = longitude;
    }






    public Participant() {
    }

    // Statusa görə avtomatik mətni qaytaran metod (Eynilə qalır)
    public String getDynamicStatusMessage() {
        if (status == null) return "Status təyin edilməyib";
        switch (status.toUpperCase()) {
            case "NOT_STARTED":
                return "she is so relax 🛋️ (Hələ evdən çıxmayıb)";
            case "ON_THE_WAY":
                return "it is near to arrive 🚗 (Yoldadır, yaxınlaşır)";
            case "ARRIVED":
                return "oo she has arrived 🎉 (Çatıb!)";
            default:
                return status;
        }
    }

    // Getters and Setters (Hamısı yerində qalır)
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public int getEtaMinutes() {
        return etaMinutes;
    }

    public void setEtaMinutes(int etaMinutes) {
        this.etaMinutes = etaMinutes;
    }

    public String getNote() {
        return note;
    }

    public void setNote(String note) {
        this.note = note;
    }

    public Meeting getMeeting() {
        return meeting;
    }

    public void setMeeting(Meeting meeting) {
        this.meeting = meeting;
    }
}