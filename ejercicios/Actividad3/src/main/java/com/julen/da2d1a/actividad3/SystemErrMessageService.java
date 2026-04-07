package com.julen.da2d1a.actividad3;

import org.springframework.stereotype.Service;

@Service
public class SystemErrMessageService implements MessageService {
    @Override
    public void showMessage(String message) {
        System.err.println(message);
    }
}
