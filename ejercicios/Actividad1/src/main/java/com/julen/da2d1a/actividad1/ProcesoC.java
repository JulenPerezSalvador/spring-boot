package com.julen.da2d1a.actividad1;

import org.springframework.boot.CommandLineRunner;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
@Component
@Order(1)
public class ProcesoC implements CommandLineRunner {

    @Override
    public void run(String... args) throws Exception {
        System.out.println("Ejecutando: "+this.getClass().getSimpleName());
    }
}