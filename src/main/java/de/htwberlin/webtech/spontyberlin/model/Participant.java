package de.htwberlin.webtech.spontyberlin.model;

import jakarta.persistence.*;

import java.time.LocalDate;
import java.time.Period;
import java.util.Date;



@Entity
public class Participant {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private Account account;

    @ManyToOne
    private Meetup meetup;

    public Participant() {}

    public Participant(Account account, Meetup meetup) {
        this.account = account;
        this.meetup = meetup;
    }

    public Long getId() {
        return id;
    }

    public Account getAccount() {
        return account;
    }

    public Meetup getMeetup() {
        return meetup;
    }

}
