package de.htwberlin.webtech.spontyberlin.model;

import jakarta.persistence.*;

import java.time.LocalDate;
import java.time.Period;

@Entity
public class Account {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String benutzername;

    private String vorname;
    private String nachname;
    private LocalDate geburtsdatum;

    @Column(unique = true, nullable = false)
    private String email;

    public Account(String benutzername, String vorname, String nachname, LocalDate geburtsdatum, String email) {
        this.benutzername = benutzername;
        this.vorname = vorname;
        this.nachname = nachname;
        this.geburtsdatum = geburtsdatum;
        this.email = email;
    }

    public Account() {}

    public Long getId() {
        return id;
    }

    public String getBenutzername() {
        return benutzername;
    }

    public String getVorname() {
        return vorname;
    }

    public String getNachname() {
        return nachname;
    }

    public LocalDate getGeburtsdatum() {
        return geburtsdatum;
    }

    public String getEmail() {
        return email;
    }

    public int getAlter() {
        return Period.between(geburtsdatum, LocalDate.now()).getYears();
    }
}
