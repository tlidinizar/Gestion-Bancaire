package com.example.Costumer.config;

import java.security.SecureRandom;
import org.springframework.stereotype.Component;

import tools.jackson.databind.util.ArrayBuilders.FloatBuilder;

@Component
public class Rib_generator {

    private final SecureRandom random = new SecureRandom();

    public String generateRib() {
        StringBuilder rib = new StringBuilder();
        

        for (int i = 0; i < 24; i++) {
            rib.append(random.nextInt(10));
        }

        return rib.toString();
    }
}