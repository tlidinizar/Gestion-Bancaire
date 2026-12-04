package com.example.Costumer.service;



import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.Costumer.config.Rib_generator;
import com.example.Costumer.dto.AddClient_dto;
import com.example.Costumer.dto.Client_mapper;
import com.example.Costumer.dto.ConextionClient_dto;
import com.example.Costumer.dto.UpdateClient_dto;
import com.example.Costumer.entity.Client_entity;
import com.example.Costumer.repository.Client_repository;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

@Service
public  class Client_service implements Client_interface {

	
	private final Client_repository client_repository;
	
    private final Client_mapper client_mapper;

	private final PasswordEncoder passwordEncoder;
	
	private final Rib_generator rib_generator;
	
	

	
	public Client_service(Client_repository client_repository, Client_mapper client_mapper,  PasswordEncoder passwordEncoder, Rib_generator rib_generator) {
		this.client_repository = client_repository;
		this.client_mapper = client_mapper;
		this.passwordEncoder = passwordEncoder;
		this.rib_generator = rib_generator;
	}


	@Override
	public void add_user(AddClient_dto addClient_dto) {
			 if (client_repository.existsByUsername(addClient_dto.getUsername())) {
	        	    throw new ResponseStatusException(HttpStatus.CONFLICT, "Username deja utilisé ");}
		     
		            if (client_repository.existsByEmail(addClient_dto.getEmail())) {
		        	    throw new ResponseStatusException(HttpStatus.CONFLICT, "Email deja utilisé ");}
			            
			            if (client_repository.existsByTelephone(addClient_dto.getTelephone())) {
			        	    throw new ResponseStatusException(HttpStatus.CONFLICT, "Téléphone deja utilisé ");}
				            
				            if (client_repository.existsByCni(addClient_dto.getCni())) {
				        	    throw new ResponseStatusException(HttpStatus.CONFLICT, "Cni deja utilisé ");}
				            
				            addClient_dto.setPassword(
				                    passwordEncoder.encode(addClient_dto.getPassword())
				                );
				            
						           Client_entity client_entity = client_mapper.toEntity(addClient_dto);
						           client_entity.setRib(rib_generator.generateRib());

						           client_repository.save(client_entity);

	}
	
	

	@Override
	public void conextion(ConextionClient_dto conextionClient_dto) {
        Client_entity client_entity = client_repository.findByUsername(conextionClient_dto.getUsername())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.UNAUTHORIZED, "Identifiants invalides"));
        if (!passwordEncoder.matches( conextionClient_dto.getPassword(),client_entity.getPassword())) {
        	{
        	    throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Password invalides");}
        }
	}
        	
        	
       


	@Override
	public void update_user(Integer id, UpdateClient_dto updateClient_dto) {

		Client_entity client_entity = client_repository.findById(id).orElseThrow(() -> new ResponseStatusException(
                HttpStatus.NOT_FOUND, "Client introuvable"));
		
			if(updateClient_dto.getPassword() != null && !updateClient_dto.getPassword().isBlank()) {
				client_entity.setPassword(passwordEncoder.encode(updateClient_dto.getPassword()));
				}
			
		    client_mapper.updateEntity(updateClient_dto, client_entity); 

			client_repository.save(client_entity);
		
					
		}


	 public List<Client_entity> getAllClients() {
	        return client_repository.findAll();
	    }


	 public Object findByRib(String rib) {
		// TODO Auto-generated method stub
		return null;
	 }


	
		
		
		
		
		
		
		
	}

	
				            
				          
				            
			
	
	
		
		 
	
			
	


	

	
	
	
	
	