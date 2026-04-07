package com.julen.da2d1a.actividad1;

import org.springframework.boot.CommandLineRunner;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

@Component //gestiona la clase como un bean
@Order(3)
public class ProcesoA implements CommandLineRunner { //Interface que tiene el run
//comandLinner lo que hace es que es una interface que ejecuta el metodo justo depues de que springBoot se despierte
    @Override
    public void run(String... args) throws Exception {
        System.out.println("Ejecutando: "+this.getClass().getSimpleName());
    }
}
/**Sin anotaciones no muestra nada donde hay que ponerle @Component
 * para que muestre en terminal el sout por que no pone nada en terminal
 * por beans busca anotaciones para instanciar un objeto en este caso no
 * hay anotaciones por lo tanto no hace nada */

//Order ordena quien pone antes el sout