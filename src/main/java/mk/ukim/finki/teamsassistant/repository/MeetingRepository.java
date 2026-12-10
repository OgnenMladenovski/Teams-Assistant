package mk.ukim.finki.teamsassistant.repository;

import mk.ukim.finki.teamsassistant.model.Meeting;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface MeetingRepository extends JpaRepository<Meeting, Long> {
    List<Meeting> findAllByOrderByScheduledAtDesc();
}