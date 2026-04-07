package com.julen.da2d1a.actividad2;

import org.springframework.stereotype.Service;

@Service //Parte logica para codigo mas limpio
public class SystemOutMessageService implements MessageService {
    @Override
    public void showMessage(String message) {
        System.out.println(message);
    }
}
