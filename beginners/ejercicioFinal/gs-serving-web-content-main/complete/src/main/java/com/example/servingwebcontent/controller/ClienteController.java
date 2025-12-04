package com.example.servingwebcontent.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import com.example.servingwebcontent.Cliente;
import com.example.servingwebcontent.entity.ClienteEntity;
import com.example.servingwebcontent.service.ClienteService;

import jakarta.servlet.http.HttpSession;

import org.springframework.web.bind.annotation.ModelAttribute;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;

@Controller
public class ClienteController {

	@Autowired
	private ClienteService clienteService;

	@GetMapping("/formulario")
	public String mostarFormulario(@ModelAttribute Cliente cliente, Model model) {
		model.addAttribute("cliente", cliente);
		List<String> sexos = List.of("Hombre", "Mujer", "Helicoptero Apache");
		model.addAttribute("listaSexos", sexos);
		return "formulario";
	}

	@GetMapping("/listar")
	public String listarClientes(Model model) {
		List<ClienteEntity> clientes = clienteService.obtenerTodos();
		model.addAttribute("clientes", clientes);
		return "listar";
	}

	@GetMapping("/clientes")
	public String clientes(Model model, HttpSession session) {

		if (session.getAttribute("usuario") == null) {
			return "redirect:/login";
		}

		model.addAttribute("clientes", clienteService.obtenerTodos());
		return "clientes";
	}

	@PostMapping("/formulario")
	public String procesarFormulario(@ModelAttribute Cliente cliente, Model model) {
		ClienteEntity clienteEntity = new ClienteEntity();
		clienteEntity.setNombre(cliente.getNombre());
		clienteEntity.setEmail(cliente.getEmail());
		clienteEntity.setSexos(String.join(",", cliente.getSexos()));
		
		clienteService.guardarCliente(clienteEntity);
		model.addAttribute("cliente", cliente);
		//clienteService.crearTxt(cliente);
		return "resultado";
		
	}
}
