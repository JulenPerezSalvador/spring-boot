package com.julen.da2d1a.actividad5_1;

import net.datafaker.Faker;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConfig {
    @Bean
    public Faker faker() {
        return new Faker();
    }
}
