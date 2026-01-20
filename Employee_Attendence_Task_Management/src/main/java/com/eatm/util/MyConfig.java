package com.eatm.util;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

@Configuration
@ComponentScan(basePackages = "com.eatm")
public class MyConfig {

    @Bean
    public EntityManager getEM() {
        return Persistence.createEntityManagerFactory("vikas").createEntityManager();
    }

    @Bean
    public EntityTransaction getET() {
        return getEM().getTransaction();
    }
}
