package com.example.servingwebcontent;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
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
		model.addAttribute("listaSexos", 
		List.of("Hombre", "Mujer", "Helicoptero Apache"));
		return "formulario";
	}

	@PostMapping("/formulario")
	public String procesarFormulario(@ModelAttribute Cliente cliente, Model model) {
		model.addAttribute("cliente", cliente);	
		model.addAttribute("listaSexos", 
		List.of("Hombre", "Mujer", "Helicoptero Apache"));
		clienteService.crearTxt(cliente);
		return "resultado";
		
	}
}
