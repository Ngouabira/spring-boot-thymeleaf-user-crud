package com.ecpi.cours_spring_2.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.data.annotation.CreatedDate;

import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table
public class Transaction {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;
    @NotNull(message = "Veuillez saisir le montant")
    private double amount;
    @ManyToOne
    @JoinColumn(name = "client_id")
    private Client client;

    private String type;

    @ManyToOne
    @JoinColumn(name = "account_id")
    private Account account;

    @Column(updatable = false, nullable = false)
    @CreatedDate
    private LocalDateTime created_at;
}
