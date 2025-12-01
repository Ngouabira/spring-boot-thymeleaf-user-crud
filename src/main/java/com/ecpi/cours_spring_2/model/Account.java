package com.ecpi.cours_spring_2.model;

import jakarta.persistence.*;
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
public class Account {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    private double amount;
    @ManyToOne
    @JoinColumn(name = "client_id")
    private Client client;

    @Column(updatable = false, nullable = false)
    @CreatedDate
    private LocalDateTime created_at;
}
