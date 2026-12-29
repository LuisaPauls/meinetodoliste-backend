package de.htwberlin.webtech.spontyberlin.service;


import de.htwberlin.webtech.spontyberlin.model.Account;
import de.htwberlin.webtech.spontyberlin.repository.AccountRepository;
import org.springframework.stereotype.Service;


@Service
public class AccountService {


    private final AccountRepository accountRepository;

    public AccountService(AccountRepository accountRepository) {
        this.accountRepository = accountRepository;
    }

    public Account saveAccount(Account account) {
        if(accountRepository.existsByEmail(account.getEmail())) {
            throw new RuntimeException("E-Mail bereits vergeben!");
        } if (accountRepository.existsByBenutzername(account.getBenutzername())) {
            throw new RuntimeException("Benutzername bereits vergeben!");
        }
        return accountRepository.save(account)
    }


}
