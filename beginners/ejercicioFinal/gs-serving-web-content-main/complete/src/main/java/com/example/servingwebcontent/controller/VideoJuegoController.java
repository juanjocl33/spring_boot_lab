package com.example.servingwebcontent.controller;

import com.example.servingwebcontent.entity.VideojuegoEntity;
import com.example.servingwebcontent.service.VideoJuegoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import java.util.List;

@Controller
public class VideoJuegoController {
    @Autowired
    private VideoJuegoService videojuegoService;

    @GetMapping("/videojuegos")
    public String listarVideojuegos(Model model) {
        List<VideojuegoEntity> lista = videojuegoService.obtenerTodos();
        model.addAttribute("videojuegos", lista);
        return "videojuegos";
    }

}
