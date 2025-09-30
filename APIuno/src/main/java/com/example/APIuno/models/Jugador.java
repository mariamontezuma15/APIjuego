package com.example.APIuno.models;

public class Jugador {

    private Integer id;
    private Integer playHour;
    private String clasification;
    private String description;
    private String photo;

    public Jugador() {
    }

    public Jugador(Integer id, Integer playHour, String clasification, String description, String photo) {
        this.id = id;
        this.playHour = playHour;
        this.clasification = clasification;
        this.description = description;
        this.photo = photo;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Integer getPlayHour() {
        return playHour;
    }

    public void setPlayHour(Integer playHour) {
        this.playHour = playHour;
    }

    public String getClasification() {
        return clasification;
    }

    public void setClasification(String clasification) {
        this.clasification = clasification;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getPhoto() {
        return photo;
    }

    public void setPhoto(String photo) {
        this.photo = photo;
    }
}
