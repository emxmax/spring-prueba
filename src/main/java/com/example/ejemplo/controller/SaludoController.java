package com.example.ejemplo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class SaludoController {
	
	@GetMapping("/hola")
	public String Saludo() {
		return "Hola a todos, este es mi primera app con Spring Boot!!";
	}
	
	@PostMapping("/listar")
	public String Listar() {
		return "Listar empleados";
	}

}
