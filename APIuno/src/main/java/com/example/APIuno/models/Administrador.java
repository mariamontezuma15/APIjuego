package com.example.APIuno.models;

public class Administrador {

    private Integer id;
    private String post;
    private Integer timeOfExperience;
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
