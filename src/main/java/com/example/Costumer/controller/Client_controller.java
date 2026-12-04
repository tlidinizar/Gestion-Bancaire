package com.example.Costumer.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.Costumer.dto.AddClient_dto;
import com.example.Costumer.dto.Client_dto;
import com.example.Costumer.dto.ConextionClient_dto;
import com.example.Costumer.dto.UpdateClient_dto;
import com.example.Costumer.entity.Client_entity;
import com.example.Costumer.service.Client_service;
import org.springframework.web.bind.annotation.PutMapping;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;


@RestController
@RequestMapping("/clients")
public class Client_controller {
	
	private final Client_service client_service;

	public Client_controller(Client_service client_service) {
		this.client_service = client_service;
	}
	
	@PostMapping("/add")
	public void addClients(@RequestBody AddClient_dto addClient_dto) {
		client_service.add_user(addClient_dto);
	}
	
	@PostMapping("/conextion")
	public void conextion(@RequestBody ConextionClient_dto conextionClient_dto ) {
		client_service.conextion(conextionClient_dto);
	}
	
	@PutMapping("update/{id}")
	public void update(@PathVariable Integer id, @RequestBody UpdateClient_dto updateClient_dto) {
		client_service.update_user(id, updateClient_dto);
		
	}
	
	@GetMapping
	public List<Client_entity> getClients(){
		return client_service.getAllClients();
		
	}
	
	
	
	
	
	
	
	

}
