package repository;
import org.springframework.data.jpa.repository.JpaRepository;
import de.htwberlin.webtech.spontyberlin.model.Meetup;

public interface MeetupRepository extends JpaRepository<Meetup, Long> {
}
