package com.method.factory.implementations;

import com.method.factory.interfaces.Notificacion;


public class NotificacionSMS implements Notificacion{

    @Override
    public String enviar(){
        return "La notificación fue enviada por SMS";
    }
    
}
