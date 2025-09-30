package com.example.APIuno.models;

import java.time.LocalDate;

public class Usuario {
    //id entero
    //nombre String
    // fecha nacimiento localdate
    //correo
    //contraseña
    //pais String ENUM
    //region

    private Integer id;
    private String fullName;
    private LocalDate birthDate;
    private String email;
    private String password;
    private String country;
    private String region;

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


