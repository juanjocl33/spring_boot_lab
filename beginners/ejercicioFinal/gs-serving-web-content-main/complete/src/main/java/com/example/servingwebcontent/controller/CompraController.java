package com.example.servingwebcontent.controller;

import com.example.servingwebcontent.entity.ClienteEntity;
import com.example.servingwebcontent.entity.CompraEntity;
import com.example.servingwebcontent.entity.VideojuegoEntity;

import com.example.servingwebcontent.repository.ClienteRepository;
import com.example.servingwebcontent.repository.VideoJuegoRepository;

import jakarta.servlet.http.HttpSession;

import com.example.servingwebcontent.repository.CompraRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class CompraController {
    @Autowired
    private ClienteRepository clienteRepository;

    @Autowired
    private VideoJuegoRepository videoJuegoRepository;

    @Autowired
    private CompraRepository compraRepository;

    @GetMapping("/comprar")
    public String mostrarFormularioCompra(Model model) {

        model.addAttribute("clientes", clienteRepository.findAll());
        model.addAttribute("videojuegos", videoJuegoRepository.findAll());

        return "comprar";
    }

    @GetMapping("/compras")
    public String listarCompras(Model model) {

        model.addAttribute("compras", compraRepository.findComprasConDetalle());

        return "compras";
    }

    @PostMapping("/comprar")
    public String procesarCompra(
            @RequestParam Integer clienteId,
            @RequestParam Integer videojuegoId
    ) {

        // 1. Buscar el cliente
        ClienteEntity cliente = clienteRepository.findById(clienteId).orElse(null);

        // 2. Buscar el videojuego
        VideojuegoEntity videojuego = videoJuegoRepository.findById(videojuegoId).orElse(null);

        // 3. Crear la compra
        CompraEntity compra = new CompraEntity(cliente, videojuego);

        // 4. Guardar en la base
        compraRepository.save(compra);

        return "redirect:/compras";  // luego crearemos esta pantalla
    }



}
