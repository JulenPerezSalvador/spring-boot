package com.julen.da2d1a.actividad3;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

/**@Primary lo que hace es que siempre utilizara
 * el metodo de la clase que indique @Primary a ser que
 * utilize el @Qualifier que en este caso es el C y salta el mensaje de error*/
@Service
@Primary
public class SystemOutMessageService implements MessageService {
    @Override
    public void showMessage(String message) {
        System.out.println(message);
    }
}
