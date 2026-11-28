package com.example.Costumer.service;

import com.example.Costumer.dto.AddClient_dto;
import com.example.Costumer.dto.ConextionClient_dto;
import com.example.Costumer.dto.UpdateClient_dto;

public interface Client_interface {
	
	public void add_user(AddClient_dto addClient_dto);
	
	public void conextion(ConextionClient_dto conextionClient_dto );
	
	public void update_user(Integer id, UpdateClient_dto updateClient_dto);






	
}