package com.example.Costumer.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.Costumer.entity.Client_entity;


@Repository
public interface Client_repository extends JpaRepository<Client_entity, Integer> {

	   	boolean existsByUsername(String username);
	    boolean existsByEmail(String email);
	    boolean existsByCni(String cni);
	    boolean existsByTelephone(Long telephone);
	    
	    Optional<Client_entity> findByUsername(String username);
	    Optional<Client_entity> findByRib(String rib);

		
	

}
