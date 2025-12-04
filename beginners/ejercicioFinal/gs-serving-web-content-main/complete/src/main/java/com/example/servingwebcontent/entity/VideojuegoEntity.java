package com.example.servingwebcontent.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.GeneratedValue;

@Entity
public class VideojuegoEntity {

    @Id
    @GeneratedValue
    private Integer id;

    private String nombreVideoJuego;
    private String genero;
    private String plataforma;
    private Double precio;

    public VideojuegoEntity() {
    }

    public VideojuegoEntity(String nombreVideoJuego, String genero, String plataforma, Double precio) {
        this.nombreVideoJuego = nombreVideoJuego;
        this.genero = genero;
        this.plataforma = plataforma;
        this.precio = precio;

    }

    public Integer getId() {
        return id;
    }

    public String getNombreVideoJuego() {
        return nombreVideoJuego;
    }

    public void setNombreVideoJuego(String nombreVideoJuego) {
        this.nombreVideoJuego = nombreVideoJuego;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public String getPlataforma() {
        return plataforma;
    }

    public void setPlataforma(String plataforma) {
        this.plataforma = plataforma;
    }

    public Double getPrecio() {
        return precio;
    }

    public void setPrecio(Double precio) {
        this.precio = precio;
    }

}
