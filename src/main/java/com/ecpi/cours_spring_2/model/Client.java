package com.ecpi.cours_spring_2.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


@Entity
@Table
public class Client {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;
    @NotNull(message = "Veuillez saisir votre nom")
    @Size(min = 2, max = 100)
    private String fullname;
    @NotNull(message="Veuillez saisir le numéro de la carte d'identité")
    @Column(unique = true)
    private String idcard;

    public Client(Long id, String fullname, String idcard) {
        this.id = id;
        this.fullname = fullname;
        this.idcard = idcard;
    }

    public Client(String fullname, String idcard) {
        this.fullname = fullname;
        this.idcard = idcard;
    }

    public Client() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getFullname() {
        return fullname;
    }

    public void setFullname(String fullname) {
        this.fullname = fullname;
    }

    public String getIdcard() {
        return idcard;
    }

    public void setIdcard(String idcard) {
        this.idcard = idcard;
    }
}
