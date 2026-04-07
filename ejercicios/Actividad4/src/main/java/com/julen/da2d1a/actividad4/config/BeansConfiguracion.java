package com.julen.da2d1a.actividad4.config;
/**Clase la cual crea un objeto faker*/
import com.github.javafaker.Faker;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration //Le dice a Spring que va crear un objeto que no es suyo
public class BeansConfiguracion {

    @Bean //Guarda y dale el objeto a quien te lo pida
    public Faker faker() {
        return new Faker();
    }
}