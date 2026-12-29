package de.htwberlin.webtech.spontyberlin.service;

import de.htwberlin.webtech.spontyberlin.model.Account;
import de.htwberlin.webtech.spontyberlin.model.Meetup;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Service;
import de.htwberlin.webtech.spontyberlin.repository.MeetupRepository;
import java.util.List;

@Service
public class MeetupService {

    private final MeetupRepository meetupRepository;

    public MeetupService(MeetupRepository meetupRepository) {
        this.meetupRepository = meetupRepository;
    }

    public Meetup saveMeetup(Meetup meetup) {
        return meetupRepository.save(meetup);
    }

    public List<Meetup> getAllMeetups() { return meetupRepository.findAll(); }

    public void deleteById(Long id) { meetupRepository.deleteById(id);}

    public Meetup updateMeetup(Long id, Meetup meetup) {

        Meetup existingMeetup = meetupRepository.findById(id).orElseThrow() -> new RuntimeException("Meetup nicht gefunden"));

        existingMeetup.setTitle(meetup.getTitle());
        existingMeetup.setLocation(meetup.getLocation());
        existingMeetup.setCategory(meetup.getCategory());
        existingMeetup.setDate(meetup.getDate());
        existingMeetup.setTime(meetup.getTime());

        existingMeetup.setMaxParticipants(meetup.getMaxParticipants());

        return meetupRepository.save(existingMeetup);

    }
}
