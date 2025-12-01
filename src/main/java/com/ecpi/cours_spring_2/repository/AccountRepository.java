package com.ecpi.cours_spring_2.repository;

import com.ecpi.cours_spring_2.model.Account;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AccountRepository extends JpaRepository<Account, Long> {
}
