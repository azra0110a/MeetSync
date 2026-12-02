package az.itbrains.repository;

import az.itbrains.model.Message;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MessageRepository extends JpaRepository<Message, Long> {
    // Konkret görüşə aid bütün mesajları tarixinə görə sıralayıb gətirmək üçün
    List<Message> findByMeetingIdOrderBySentAtAsc(Long meetingId);
}