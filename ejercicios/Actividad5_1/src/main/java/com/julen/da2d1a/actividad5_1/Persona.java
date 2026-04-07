package com.julen.da2d1a.actividad5_1;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.Period;

@Data
@NoArgsConstructor // Constructor vacío
@AllArgsConstructor // Constructor con todos los atributos
public class Persona {
    private String nombre;
    private String apellidos;
    private String DNI;
    private LocalDate fecha_nacimiento;

    public int getEdad(){
        return Period.between(fecha_nacimiento, LocalDate.now()).getYears(); //calcula la fecha de nacimiento hasta el año actual
    }
}





