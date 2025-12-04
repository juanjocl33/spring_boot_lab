package com.example.servingwebcontent.service;

import org.springframework.stereotype.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import com.example.servingwebcontent.repository.VideoJuegoRepository;
import com.example.servingwebcontent.entity.VideojuegoEntity;
import java.util.ArrayList;

@Service
public class VideoJuegoService {
    @Autowired
    private VideoJuegoRepository videoJuegoRepository;

    public void guardarVideojuego(VideojuegoEntity videojuego) {
        videoJuegoRepository.save(videojuego);
    }

    public List<VideojuegoEntity> obtenerTodos() {
        List<VideojuegoEntity> lista = new ArrayList<>();

        videoJuegoRepository.findAll().forEach(lista::add);
        return lista;
    }
}
