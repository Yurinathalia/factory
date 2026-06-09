package com.method.factory.factory;

import com.method.factory.implementations.NotificacionEmail;
import com.method.factory.implementations.NotificacionSMS;
import com.method.factory.implementations.NotificacionWhatsapp;
import com.method.factory.interfaces.Notificacion;

public class NotificacionFactory {

    public static Notificacion crearNotificacion(String tipo) {

        if (tipo.equalsIgnoreCase("email")) {
            return new NotificacionEmail();
        }
        if (tipo.equalsIgnoreCase("sms")) {
            return new NotificacionSMS();
        }
        if (tipo.equalsIgnoreCase("whatsapp")) {
            return new NotificacionWhatsapp();
        }

        throw new IllegalArgumentException("Tipo de notificacion no valido: " + tipo);
    }

}
