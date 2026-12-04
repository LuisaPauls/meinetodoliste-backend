package service;

import de.htwberlin.webtech.spontyberlin.model.Meetup;
import org.springframework.stereotype.Service;
import repository.MeetupRepository;


@Service
public class MeetupService {

    private final MeetupRepository meetupRepository;

    public MeetupRepository(MeetupRepository meetupRepository) {
        this.meetupRepository = meetupRepository;
    }

    public Meetup saveMeetup(Meetup meetup) {
        return meetupRepository.save(meetup);
    }
}
