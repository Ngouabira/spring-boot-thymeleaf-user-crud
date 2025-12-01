package com.ecpi.cours_spring_2.repository;

import com.ecpi.cours_spring_2.model.Client;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClientRepository extends JpaRepository<Client, Long> {
}
