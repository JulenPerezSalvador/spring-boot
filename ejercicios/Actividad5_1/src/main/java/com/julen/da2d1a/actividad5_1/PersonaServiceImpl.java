package com.julen.da2d1a.actividad5_1;

import net.datafaker.Faker;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.ZoneId;
import java.util.ArrayList;
import java.util.List;

@Service
public class PersonaServiceImpl implements PersonaService {
    @Autowired
    private Faker faker;

    @Override
    public Persona findOne() {
        return new Persona(
                faker.name().firstName(),
                faker.name().lastName(),
                faker.idNumber().valid(),
                faker.date().birthday().toInstant().atZone(ZoneId.systemDefault()).toLocalDate()
                //Crea una fecha aleatoria mediante el instant y lo tansforma al LocalDate para que sea compatible
        );
    }

    @Override
    public List<Persona> find(int count) {
        List<Persona> personas = new ArrayList<>();
        for (int i = 0; i < count; i++) {
            personas.add(findOne());
        }
        return personas;
    }
}