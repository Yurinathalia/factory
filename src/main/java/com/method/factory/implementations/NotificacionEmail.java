package com.method.factory.implementations;

import com.method.factory.interfaces.Notificacion;


public class NotificacionEmail implements Notificacion{

    @Override
    public String enviar(){
        return "La notificación fue enviada por email";
    }
    
}
