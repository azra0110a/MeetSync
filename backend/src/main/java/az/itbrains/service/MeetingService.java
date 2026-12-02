package az.itbrains.service;

import az.itbrains.model.Meeting;
import az.itbrains.repository.MeetingRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;
@Service
public class MeetingService {

    private final MeetingRepository meetingRepository;

    public MeetingService(MeetingRepository meetingRepository) {
        this.meetingRepository = meetingRepository;
    }

    // Görüş yaratmaq
    public Meeting createMeeting(Meeting meeting) {
        // Unikal dəvət kodu yaradırıq (məsələn, 6 simvolluq böyük hərf və rəqəmlər)
        String uniqueCode = UUID.randomUUID().toString().substring(0, 6).toUpperCase();

        // Kodun bazada unikal olduğundan əmin olmaq üçün yoxlama edə bilərik
        // (və ya sadəcə olaraq birbaşa təyin edə bilərik)
        meeting.setInviteCode(uniqueCode);

        return meetingRepository.save(meeting);
    }

    // Dəvət kodu ilə axtarış
    public Meeting getMeetingByCode(String inviteCode) {
        return meetingRepository.findByInviteCode(inviteCode)
                .orElseThrow(() -> new RuntimeException("Görüş tapılmadı, kod: " + inviteCode));
    }

    // Bütün görüşlərin siyahısı
    public List<Meeting> getAllMeetings() {
        return meetingRepository.findAll();
    }

    // Görüşü ID-ə görə silmək
    // Parol ilə görüşü silmək
    public void deleteMeeting(Long id, String password) {
        Meeting meeting = meetingRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Görüş tapılmadı!"));

        // Əgər görüşün parolu varsa və daxil edilən parol uyğun gəlmirsə
        if (meeting.getPassword() != null && !meeting.getPassword().equals(password)) {
            throw new RuntimeException("Parol səhvdir!");
        }

        meetingRepository.delete(meeting);
    }
    // Kateqoriyaya görə görüşlərin siyahısını gətirmək
    public List<Meeting> getMeetingsByCategory(String category) {
        return meetingRepository.findByCategory(category);
    }
}