package de.htwberlin.webtech.spontyberlin.controller;

import de.htwberlin.webtech.spontyberlin.model.Meetup;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import de.htwberlin.webtech.spontyberlin.service.MeetupService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import java.util.List;

@CrossOrigin(origins = {"http://localhost:5173", "https://spontyberlin-fronted.onrender.com"})
@RestController
public class MeetupController {

    private final MeetupService meetupService;

    @GetMapping("/meetup")
    public List<Meetup> getMeetups() { return meetupService.getAllMeetups(); }

    public MeetupController(MeetupService meetupService) {
        this.meetupService = meetupService;
    }

    @PostMapping("/meetup")
    public Meetup createMeetup(@RequestBody Meetup meetup) {
        return meetupService.saveMeetup(meetup);
    }
}

