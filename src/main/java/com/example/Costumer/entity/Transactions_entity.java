package com.example.Costumer.entity;

import java.time.LocalDateTime;

import com.example.Costumer.enums.Type_transaction;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Data
public class Transactions_entity {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;

	@Enumerated(EnumType.STRING)
	private Type_transaction type;
	
	private Float montant;

	private LocalDateTime date;

	private String sender;
	
	private String receiver;

	@Column( length = 24)
	private String rib_sender;

	@Column(length = 24)
	private String rib_receiver;
		
	

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}


	public Float getMontant() {
		return montant;
	}

	public void setMontant(Float montant) {
		this.montant = montant;
	}

	public LocalDateTime getDate() {
		return date;
	}

	public void setDate(LocalDateTime date) {
		this.date = date;
	}

	public String getSender() {
		return sender;
	}

	public void setSender(String sender) {
		this.sender = sender;
	}

	public String getReceiver() {
		return receiver;
	}

	public void setReceiver(String receiver) {
		this.receiver = receiver;
	}

	public String getRib_sender() {
		return rib_sender;
	}

	public void setRib_sender(String rib_sender) {
		this.rib_sender = rib_sender;
	}

	public String getRib_receiver() {
		return rib_receiver;
	}

	public void setRib_receiver(String rib_receiver) {
		this.rib_receiver = rib_receiver;
	}

	public Type_transaction getType() {
		return type;
	}

	public void setType(Type_transaction type) {
		this.type = type;
	}

	

	
	
}


