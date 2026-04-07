package com.julen.da2d1a.actividad4;


import com.github.javafaker.Faker;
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
    /**Libreria externa para crear datos falsos que tiene metodos
     * que sirve para generar frases aleatorias
     * mediante quot() o character()*/
    private final Faker faker;

    public ProcesoA(MessageService messageService, Faker faker) {
        this.messageService = messageService;
        this.faker = faker;
    }

    @Override
    public void run(String... args) throws Exception {
        messageService.showMessage("Ejecutando la frase: " + getClass().getSimpleName());
        System.out.println("Frase: " + faker.backToTheFuture().quote());
    }
}
