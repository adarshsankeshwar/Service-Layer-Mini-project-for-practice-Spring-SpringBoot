package com.kodnest.serviceLayer1Sp.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.kodnest.serviceLayer1Sp.service.ClientService;

@Controller
@RequestMapping("/api")
public class ClientController {
	
	ClientService clientService;
	
	public ClientController(ClientService clientService) {
		this.clientService = clientService;
	}
	
	@RequestMapping("/display")
	public String displayFullName(@RequestParam("firstName") String firstName, @RequestParam ("lastName") String lastName, Model model) {
		
		String fullName = clientService.concatinateNames(firstName, lastName);
		model.addAttribute("fullName", fullName);
		return "result";
	}
}
