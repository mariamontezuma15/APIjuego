package com.example.APIuno.models;

import jakarta.persistence.*;

@Entity
public class Administrador {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(length = 200)
    private String post;
    @Column(nullable = false)
    private Integer timeOfExperience;
    @Column(length = 50,nullable = false)
    private String speciality;

    public Administrador() {
    }

    public Administrador(Integer id, String post, Integer timeOfExperience, String speciality) {
        this.id = id;
        this.post = post;
        this.timeOfExperience = timeOfExperience;
        this.speciality = speciality;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getPost() {
        return post;
    }

    public void setPost(String post) {
        this.post = post;
    }

    public Integer getTimeOfExperience() {
        return timeOfExperience;
    }

    public void setTimeOfExperience(Integer timeOfExperience) {
        this.timeOfExperience = timeOfExperience;
    }

    public String getSpeciality() {
        return speciality;
    }

    public void setSpeciality(String speciality) {
        this.speciality = speciality;
    }
}
