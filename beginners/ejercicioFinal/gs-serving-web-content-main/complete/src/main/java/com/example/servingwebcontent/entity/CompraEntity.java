package com.example.servingwebcontent.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
public class CompraEntity {

    @Id
    @GeneratedValue
    private Integer id;

    @ManyToOne
    private ClienteEntity cliente;
    @ManyToOne
    private VideojuegoEntity videojuego;

    private LocalDateTime fechaCompra;
    private Double precioTotal;

    public CompraEntity() {
    }

    /* 
    public CompraEntity(ClienteEntity cliente, VideojuegoEntity videojuego, LocalDateTime fechaCompra, Double precioTotal) {
        this.cliente = cliente;
        this.videojuego = videojuego;
        this.fechaCompra = LocalDateTime.now();
        this.precioTotal = videojuego.getPrecio();
    }
    */
    public CompraEntity(ClienteEntity cliente, VideojuegoEntity videojuego) {
        this.cliente = cliente;
        this.videojuego = videojuego;
        this.fechaCompra = LocalDateTime.now();
        this.precioTotal = videojuego.getPrecio();
    }

    public Integer getId() {
        return id;
    }

    public ClienteEntity getCliente() {
        return cliente;
    }

    public void setCliente(ClienteEntity cliente) {
        this.cliente = cliente;
    }

    public VideojuegoEntity getVideojuego() {
        return videojuego;
    }

    public void setVideojuego(VideojuegoEntity videojuego) {
        this.videojuego = videojuego;
    }

    public LocalDateTime getFechaCompra() {
        return fechaCompra;
    }

    public void setFechaCompra(LocalDateTime fechaCompra) {
        this.fechaCompra = fechaCompra;
    }

    public Double getPrecioTotal() {
        return precioTotal;
    }

    public void setPrecioTotal(Double precioTotal) {
        this.precioTotal = precioTotal;
    }
}
