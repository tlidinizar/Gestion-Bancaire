package com.example.Costumer.dto;

import org.springframework.stereotype.Component;

import com.example.Costumer.entity.Client_entity;


@Component
public class Client_mapper {

	  // Entity -> DTO
    public Client_dto toDto(Client_entity entity) {
        Client_dto client_dto = new Client_dto();
        client_dto.setId(entity.getId());
        client_dto.setUsername(entity.getUsername());
        client_dto.setSolde(entity.getSolde());
        client_dto.setRib(entity.getRib());

        return client_dto;
    }

    // DTO -> Entity
    public Client_entity toEntity(Client_dto client_dto) {
        Client_entity client_entity = new Client_entity();
        client_entity.setId(client_dto.getId());
        client_entity.setUsername(client_dto.getUsername());
        client_entity.setRib(client_dto.getRib());
        client_entity.setSolde(client_dto.getSolde());

        return client_entity;
    }
  
    // Entity -> DTO
    public AddClient_dto toDto1(Client_entity add_entity) {
        AddClient_dto addClient_dto = new AddClient_dto();
        addClient_dto.setUsername(add_entity.getUsername());
        addClient_dto.setTelephone(add_entity.getTelephone());
        addClient_dto.setEmail(add_entity.getEmail());
        addClient_dto.setPassword(add_entity.getPassword());
        addClient_dto.setCni(add_entity.getCni());

        return addClient_dto;
    }

    // DTO -> Entity
    public Client_entity toEntity(AddClient_dto addClient_dto) {
        Client_entity addClient_entity = new Client_entity();
        addClient_entity.setUsername(addClient_dto.getUsername());
        addClient_entity.setTelephone(addClient_dto.getTelephone());
        addClient_entity.setEmail(addClient_dto.getEmail());
        addClient_entity.setPassword(addClient_dto.getPassword());
        addClient_entity.setCni(addClient_dto.getCni());
        
        return addClient_entity;
    }
    
    // Entity -> DTO
    public ConextionClient_dto toDto2(Client_entity conextionClient) {
        ConextionClient_dto conextionClient_dto = new ConextionClient_dto();
        conextionClient_dto.setUsername(conextionClient.getUsername());
        conextionClient_dto.setPassword(conextionClient.getPassword());
        

        return conextionClient_dto;
    }

    // DTO -> Entity
    public Client_entity toEntity(ConextionClient_dto conextionClient_dto) {
        Client_entity conextionClient_entity = new Client_entity();
        conextionClient_entity.setUsername(conextionClient_dto.getUsername());
        conextionClient_entity.setPassword(conextionClient_dto.getPassword());
        
        return conextionClient_entity;
    }
    
    // Entity -> DTO
    public UpdateClient_dto toDto3(Client_entity update_entity) {
        UpdateClient_dto updateClient_dto = new UpdateClient_dto();
       // updateClient_dto.setId(update_entity.getId());
        updateClient_dto.setUsername(update_entity.getUsername());
        updateClient_dto.setTelephone(update_entity.getTelephone());
        updateClient_dto.setEmail(update_entity.getEmail());
        updateClient_dto.setPassword(update_entity.getPassword());
        updateClient_dto.setCni(update_entity.getCni());

        return updateClient_dto;
    }

    // DTO -> Entity
    public Client_entity toEntity(UpdateClient_dto updateClient_dto) {
        Client_entity updateClient_entity = new Client_entity();
        //updateClient_entity.setId(updateClient_dto.getId());
        updateClient_entity.setUsername(updateClient_dto.getUsername());
        updateClient_entity.setTelephone(updateClient_dto.getTelephone());
        updateClient_entity.setEmail(updateClient_dto.getEmail());
        updateClient_entity.setPassword(updateClient_dto.getPassword());
        updateClient_entity.setCni(updateClient_dto.getCni());
        
        return updateClient_entity;
    }

    public void updateEntity(UpdateClient_dto updateClient_dto, Client_entity client_entity) {
        client_entity.setUsername(updateClient_dto.getUsername());
        client_entity.setTelephone(updateClient_dto.getTelephone());
        client_entity.setEmail(updateClient_dto.getEmail());
        client_entity.setCni(updateClient_dto.getCni());
    }



	

		
	
}