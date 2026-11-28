package com.example.Costumer.repository;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.Costumer.entity.Transactions_entity;

@Repository
public interface Transactions_repository extends JpaRepository<Transactions_entity, Integer> {


}
