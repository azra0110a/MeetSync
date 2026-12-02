package az.itbrains.repository;

import az.itbrains.model.Participant;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ParticipantRepository extends JpaRepository<Participant, Long> {
    List<Participant> findByMeetingId(Long meetingId);

    // YENİ: Qeyd mətnində müəyyən söz olan iştirakçıları tapmaq
    List<Participant> findByNoteContainingIgnoreCase(String keyword);
}
