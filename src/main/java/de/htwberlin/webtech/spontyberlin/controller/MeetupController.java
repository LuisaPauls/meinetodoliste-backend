package de.htwberlin.webtech.spontyberlin.controller;

import de.htwberlin.webtech.spontyberlin.model.Meetup;
import org.springframework.web.bind.annotation.*;
import de.htwberlin.webtech.spontyberlin.service.MeetupService;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;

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

    @DeleteMapping("/meetup/{id}")
    public void deleteMeetup(@PathVariable Long id) {
        meetupService.deleteMeetup(id);
    }

    @PutMapping("/meetup/{id}")
    public Meetup putMeetup(@PathVariable Long id, @RequestBody Meetup meetup) {
        return meetupService.updateMeetup(id, meetup);
    }
}

