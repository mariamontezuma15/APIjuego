package com.example.APIuno.models;

import jakarta.persistence.*;

@Entity
public class Jugador {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false)
    private Integer playHour;
    @Column(length = 50, nullable = false)
    private String clasification;
    @Column(length = 200)
    private String description;
    @Column(length = 200)
    private String photo;

    //relacion 1 a 1
    //defino FK
    @OneToOne
    @JoinColumn(name = "fk_usuario", referencedColumnName = "id")
     private Usuario usuario;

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
