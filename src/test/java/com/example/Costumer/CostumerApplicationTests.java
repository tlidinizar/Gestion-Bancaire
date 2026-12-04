package com.example.Costumer;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.example.Costumer.entity.Client_entity;
import com.example.Costumer.repository.Client_repository;
import com.example.Costumer.service.Client_service;
import com.example.Costumer.service.Transactions_service;

@ExtendWith(MockitoExtension.class)
class ClientServiceTest {

    @Mock
    private Client_repository client_repository;

    @InjectMocks
    private Transactions_service transactions_service;
    
    @InjectMocks
    private Client_service client_service;

    @Test
    void retraitSoldeInsuffisantEstRefuse() {
        Client_entity client = new Client_entity();
        client.setSolde(1000f);
        when(client_repository.findByRib("RIB1")).thenReturn(Optional.of(client));

        org.junit.jupiter.api.Assertions.assertThrows(
                org.springframework.web.server.ResponseStatusException.class,
                () -> transactions_service.retrait(3000f, "RIB1"));

        assertEquals(1000f, client.getSolde(), 0.001f);
    }
}