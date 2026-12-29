package de.htwberlin.webtech.spontyberlin.controller;

import de.htwberlin.webtech.spontyberlin.model.Participant;
import de.htwberlin.webtech.spontyberlin.service.ParticipantService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class ParticipantController {

    private final ParticipantService participantService;

    public ParticipantController(ParticipantService participantService) {
        this.participantService = participantService;
    }

    @PostMapping("/participant/{accountId}/{meetupId}")
    public Participant joinMeetup(@PathVariable Long accountId, @PathVariable Long meetupId) {
        return participantService.joinMeetup(accountId, meetupId);
    }

    @DeleteMapping("/participant/{participantId}")
    public void cancelParticipation(@PathVariable Long participantId) {
        participantService.cancelParticipants(participantId);
    }

    @GetMapping("/participant/account/{accountId}")
    public List<Participant> getMyParticipations(@PathVariable Long accountId) {
        return participantService.getMyParticipations(accountId);
    }
}
