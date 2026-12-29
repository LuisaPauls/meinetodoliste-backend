package de.htwberlin.webtech.spontyberlin.service;

import de.htwberlin.webtech.spontyberlin.model.Account;
import de.htwberlin.webtech.spontyberlin.model.Meetup;
import de.htwberlin.webtech.spontyberlin.model.Participant;
import de.htwberlin.webtech.spontyberlin.repository.AccountRepository;
import de.htwberlin.webtech.spontyberlin.repository.MeetupRepository;
import de.htwberlin.webtech.spontyberlin.repository.ParticipantRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ParticipantService {

    private final ParticipantRepository participantRepository;

    private final AccountRepository accountRepository;
    private final MeetupRepository meetupRepository;

    public ParticipantService(ParticipantRepository participantRepository, AccountRepository accountRepository, MeetupRepository meetupRepository) {
        this.participantRepository = participantRepository;
        this.accountRepository = accountRepository;
        this.meetupRepository = meetupRepository;
    }

    public Participant joinMeetup(Long accountId, Long meetupId) {
        Account account = accountRepository.findById(accountId).orElseThrow(() -> new RuntimeException("Account nicht gefunden"));

        Meetup meetup = meetupRepository.findById(meetupId).orElseThrow(() -> new RuntimeException("Meetup nicht gefunden"));

        if(participantRepository.existsByAccountIdAndMeetupId(accountId, meetupId)) {
            throw new RuntimeException("Du hast bereits zugesagt!");
        } if (participantRepository.countByMeetupId(meetupId) >= meetup.getMaxParticipants()) {
            throw new RuntimeException(("Das Meetup ist bereits voll!");
        }

        Participant participant = new Participant(account, meetup);

        return participantRepository.save(participant);

    }

    public void cancelParticipants(Long participantId) {
        participantRepository.deleteById(participantId);
    }

    public List<Participant> getMyParticipations(Long accountId) {
        return participantRepository.findByAccountId(accountId);
    }
}
