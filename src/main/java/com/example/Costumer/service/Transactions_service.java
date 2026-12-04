package com.example.Costumer.service;


import java.time.LocalDateTime;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import com.example.Costumer.dto.Client_dto;
import com.example.Costumer.entity.Client_entity;
import com.example.Costumer.entity.Transactions_entity;
import com.example.Costumer.enums.Type_transaction;
import com.example.Costumer.repository.Client_repository;
import com.example.Costumer.repository.Transactions_repository;


@Service
public class Transactions_service {
	
	
	private final Transactions_repository transactions_repository;
	
	private final Client_repository client_repository;

	
	public Transactions_service(Transactions_repository transactions_repository, Client_repository client_repository ) {
		this.transactions_repository = transactions_repository;
		this.client_repository = client_repository;
	}
	

	
	@Transactional
	public void depot(Float montant, String rib) {
	    if (montant == null || montant <= 0) {
	        throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Montant invalide");
	    }

	    Client_entity client_entity = client_repository.findByRib(rib)
	            .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Rib introuvable"));

	    client_entity.setSolde(client_entity.getSolde() + montant);
	    client_repository.save(client_entity);
	}
	
	
		
	@Transactional
	public void retrait(Float montant, String rib) {
		if (montant == null || montant <= 0) {
	        throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Montant invalide");
	    }

	    Client_entity client_entity = client_repository.findByRib(rib)
	            .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Rib introuvable"));
	    
	    if (client_entity.getSolde() < montant) {
	        throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Solde insuffisant");
	    }

	    client_entity.setSolde(client_entity.getSolde() - montant);
	    client_repository.save(client_entity);
		}
	
	
	
	@Transactional
	public void afficherHistorique(String rib) {
			
		}
	@Transactional
	public void virement(Float montant, String ribSender, String ribReceiver) {
		Client_entity sender = client_repository.findByRib(ribSender)
	            .orElseThrow(() -> new ResponseStatusException(
	                    HttpStatus.NOT_FOUND, "RIB Sender introuvable"));

	    Client_entity receiver = client_repository.findByRib(ribReceiver)
	            .orElseThrow(() -> new ResponseStatusException(
	                    HttpStatus.NOT_FOUND, "RIB Receiver introuvable"));
	    
	    if (montant <= 0) {
	        throw new ResponseStatusException(
	                HttpStatus.BAD_REQUEST, "Montant invalide");
	    }
	    
	    if (sender.getSolde() < montant) {
	        throw new ResponseStatusException(
	                HttpStatus.BAD_REQUEST, "Solde insuffisant");
	    }
	    
	        
	    sender.setSolde(sender.getSolde() - montant);
	    receiver.setSolde(receiver.getSolde() + montant);
	    
	    client_repository.save(sender);
	    client_repository.save(receiver);

	    
	    Transactions_entity transaction = new Transactions_entity();

	    transaction.setType(Type_transaction.VIREMENT);
	    transaction.setMontant(montant);
	    transaction.setDate(LocalDateTime.now());
	    
	    transaction.setReceiver(receiver.getUsername());
	    transaction.setSender(sender.getUsername());
	    
	    transaction.setRib_receiver(ribReceiver);
	    transaction.setRib_sender(ribSender);
	    
	    transactions_repository.save(transaction);


	    
		

	}



	public String findByRib(String rib) {
		// TODO Auto-generated method stub
		return rib;
	}	
		

}
