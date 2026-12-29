package de.htwberlin.webtech.spontyberlin.controller;


import de.htwberlin.webtech.spontyberlin.model.Account;
import de.htwberlin.webtech.spontyberlin.model.Meetup;
import de.htwberlin.webtech.spontyberlin.service.AccountService;
import de.htwberlin.webtech.spontyberlin.service.MeetupService;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@CrossOrigin(origins = {"http://localhost:5173", "https://spontyberlin-fronted.onrender.com"})
@RestController
public class AccountController {

    private final AccountService accountService;

    public AccountController(AccountService accountService) {
        this.accountService = accountService;
    }

    @PostMapping("/account")
    public Account createAccount(@RequestBody Account account) {
        return accountService.saveAccount(account);
    }

}
