package com.julen.da2d1a.actividad3;

import org.springframework.boot.CommandLineRunner;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

/**
 * Este ejercicio es igual que el anterior lo que pasa que es mas limpio
 * ya que creamos una interface que tiene un metodo abstracto y se crea
 * una clase que implementa esta interface para modificar el metodo a su
 * eleccion para despues utilizarlo en las demas clases que consegimos
 * con eso lo que hacemos es que las clases Procesos no tengan ningun
 * sout solo llamen a un metodo de otra clase
 *
 */

@Component
@Order(3)
public class ProcesoA implements CommandLineRunner {

    private final MessageService messageService;

    public ProcesoA(MessageService messageService) {
        this.messageService = messageService;
    }

    @Override
    public void run(String... args) throws Exception {
        messageService.showMessage("Ejecutando: " + getClass().getSimpleName());
    }
}
