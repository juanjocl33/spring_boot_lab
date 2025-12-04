package com.example.servingwebcontent.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.GeneratedValue;

@Entity
public class ClienteEntity {

    @Id
    @GeneratedValue
    private Integer id;

    private String nombre;
    private String email;

    private String sexo;

    public ClienteEntity() {
    }

    public Integer getId() {
        return id;
    }   

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getSexos() {
        return sexo;
    }

    public void setSexos(String sexos) {
        this.sexo = sexos;
    }
}
