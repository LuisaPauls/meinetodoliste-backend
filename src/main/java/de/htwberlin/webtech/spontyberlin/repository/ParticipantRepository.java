package de.htwberlin.webtech.spontyberlin.repository;

import de.htwberlin.webtech.spontyberlin.model.Participant;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ParticipantRepository extends JpaRepository<Participant, Long> {

    boolean existsByAccountIdAndMeetupId(Long accountId, Long meetupId);

    long countByMeetupId(Long meetupId);

    List<Participant> findByAccountId(Long accountId);
}
