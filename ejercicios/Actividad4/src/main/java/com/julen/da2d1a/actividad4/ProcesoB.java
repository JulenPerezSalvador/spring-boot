package com.julen.da2d1a.actividad4;

import com.github.javafaker.Faker;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

@Component
@Order(2)
public class ProcesoB implements CommandLineRunner {
    private final Faker faker;
    private final MessageService messageService;

    public ProcesoB(Faker faker, MessageService messageService) {
        this.faker = faker;
        this.messageService = messageService;
    }

    @Override
    public void run(String... args) throws Exception {
        messageService.showMessage("Ejecutando: " + getClass().getSimpleName());
        System.out.println("Frase: " + faker.backToTheFuture().quote());
    }
}