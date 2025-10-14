package com.example.APIuno.models;

import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
@Table(name="users")
public class Usuario {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(length = 50, nullable = false)
    private String fullName;
    @Column(nullable = false)
    private LocalDate birthDate;
    @Column(length = 200, nullable = false, unique = true)
    private String email;
    @Column(length = 30, nullable = false)
    private String password;
    @Column(length = 50, nullable = false)
    private String country;
    @Column(length = 50, nullable = false)
    private String region;

    //relacion 1 a 1, uso anotacion para relacion
    //marco el lado no dominante
    @OneToOne (mappedBy = "usuario")
    private Jugador jugador;

    public Usuario() {
    }

    public Usuario(Integer id, String fullName, LocalDate birthDate, String email, String password, String country, String region) {
        this.id = id;
        this.fullName = fullName;
        this.birthDate = birthDate;
        this.email = email;
        this.password = password;
        this.country = country;
        this.region = region;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public LocalDate getBirthDate() {
        return birthDate;
    }

    public void setBirthDate(LocalDate birthDate) {
        this.birthDate = birthDate;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public String getRegion() {
        return region;
    }

    public void setRegion(String region) {
        this.region = region;
    }
}


