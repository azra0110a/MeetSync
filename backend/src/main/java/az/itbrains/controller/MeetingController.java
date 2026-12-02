package az.itbrains.controller;

import az.itbrains.model.Meeting;
import az.itbrains.service.MeetingService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import jakarta.validation.Valid;
@RestController
@RequestMapping("/api/meetings")
public class MeetingController {

    private final MeetingService meetingService;

    public MeetingController(MeetingService meetingService) {
        this.meetingService = meetingService;
    }

    // 1. Yeni Görüş yaratmaq və avtomatik inviteCode təyin etmək (POST /api/meetings)


    // 2. Dəvət koduna görə görüşü tapmaq (GET /api/meetings/code/{inviteCode})
    @GetMapping("/code/{inviteCode}")
    public Meeting getMeetingByInviteCode(@PathVariable String inviteCode) {
        return meetingService.getMeetingByCode(inviteCode);
    }
    // 3. Bütün görüşlərin siyahısını gətirmək (GET /api/meetings)
    @GetMapping
    public List<Meeting> getAllMeetings() {
        return meetingService.getAllMeetings();
    }
    // 4. Görüşü silmək (DELETE /api/meetings/{id})
    // Görüşü parol ilə silmək: DELETE /api/meetings/{id}?password=123
    @DeleteMapping("/{id}")
    public String deleteMeeting(@PathVariable Long id, @RequestParam String password) {
        meetingService.deleteMeeting(id, password);
        return "Görüş parol təsdiqi ilə uğurla silindi.";
    }
    // Kateqoriyaya görə görüşləri gətirmək: GET /api/meetings/category/{category}
    @GetMapping("/category/{category}")
    public List<Meeting> getMeetingsByCategory(@PathVariable String category) {
        return meetingService.getMeetingsByCategory(category);
    }
    @PostMapping
    public Meeting createMeeting(@Valid @RequestBody Meeting meeting) {
        return meetingService.createMeeting(meeting);
    }

}