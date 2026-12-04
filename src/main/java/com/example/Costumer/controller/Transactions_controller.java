package com.example.Costumer.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.Costumer.dto.Client_dto;
import com.example.Costumer.service.Transactions_service;

@RestController
@RequestMapping("/transactions")
public class Transactions_controller {
	
	private final Transactions_service transactions_service;
	
	public Transactions_controller(Transactions_service transactions_service) {
		this.transactions_service = transactions_service;
	}
	
	@PostMapping("/depot")
	public void depot(@RequestParam String rib, @RequestParam Float montant) {
		transactions_service.depot(montant,rib);

	}
	
	@PostMapping("/retrait")
	public void retrait(@RequestParam String rib, @RequestParam Float montant) {
		transactions_service.retrait(montant,rib);

	}
	
	@PostMapping("/virement")
	public void virement( @RequestParam Float montant,
				          @RequestParam String ribSender,
				          @RequestParam String ribReceiver) {
		transactions_service.virement(montant, ribSender, ribReceiver);
}
	
}