package de.htwberlin.webtech.spontyberlin.service;

import de.htwberlin.webtech.spontyberlin.model.Meetup;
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
}
