package com.method.factory.service;

import org.springframework.stereotype.Service;

import com.method.factory.factory.NotificacionFactory;
import com.method.factory.interfaces.Notificacion;

@Service
public class NotificacionService {
    
    public String enviarNotificacion(String tipo){
        Notificacion notificacion = NotificacionFactory.crearNotificacion(tipo);
        return notificacion.enviar();
    }
    
}
