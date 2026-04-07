package com.julen.da2d1a.actividad6_1;

import net.datafaker.Faker;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Service
public class PrediccionServiceImpl implements PrediccionService {
    @Autowired
    private Faker faker;

    @Override
    public List<PrediccionDia> obtenerSemana() {
        List<PrediccionDia> lista = new ArrayList<>();
        LocalDate hoy = LocalDate.now();

        for (int i = 0; i < 7; i++) {
            lista.add(new PrediccionDia(
                    hoy.plusDays(i),
                    faker.number().numberBetween(0, 101), //Probabilidad de precipitación
                    faker.number().numberBetween(0, 11), //Temperatura mínima
                    faker.number().numberBetween(10, 21), //Temperatura máxima
                    faker.number().numberBetween(0, 6) //Nivel de alerta UV
            ));
        }
        return lista;
    }
}
