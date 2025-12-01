package com.ecpi.cours_spring_2.service;

import com.ecpi.cours_spring_2.model.Account;
import com.ecpi.cours_spring_2.repository.AccountRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class AccountService {

    private  AccountRepository accountRepository;

    public List<Account> findAll(){
        return accountRepository.findAll();
    }

    public Account create(Account account){
        return accountRepository.save(account);
    }

    public Account update(Account account){
        return accountRepository.save(account);
    }

    public void delete(Long id){
        accountRepository.deleteById(id);
    }

    public Optional<Account> find(Long id){
        return accountRepository.findById(id);
    }

}
