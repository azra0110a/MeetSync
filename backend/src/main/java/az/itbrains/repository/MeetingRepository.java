package az.itbrains.repository;

import az.itbrains.model.Meeting;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface MeetingRepository extends JpaRepository<Meeting, Long> {
    Optional<Meeting> findByInviteCode(String inviteCode);

    // YENİ: Kateqoriyaya görə görüşləri tapmaq üçün
    List<Meeting> findByCategory(String category);


}