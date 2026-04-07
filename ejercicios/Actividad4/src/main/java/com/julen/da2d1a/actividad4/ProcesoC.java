package com.julen.da2d1a.actividad4;

import com.github.javafaker.Faker;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

@Component
@Order(1)
public class ProcesoC implements CommandLineRunner {

    private final MessageService messageService;
    private final Faker faker;

    public ProcesoC(@Qualifier("systemErrMessageService") MessageService messageService, Faker faker) {
        this.messageService = messageService;
        this.faker = faker;
    }

    @Override
    public void run(String... args) throws Exception {
        messageService.showMessage("Ejecutando: " + getClass().getSimpleName());
        System.out.println("Frase: " + faker.gameOfThrones().quote());//quote lo que hace es sacarnos un string de manera aleatoria
    }
}