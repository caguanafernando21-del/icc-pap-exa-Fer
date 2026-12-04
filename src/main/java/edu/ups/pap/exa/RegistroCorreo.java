package edu.ups.pap.exa;

import java.util.Set;
import java.util.regex.Pattern;

import javax.sound.midi.Patch;

public final class RegistroCorreo implements Registro {
    // private final Registro siguiente;
    public RegistroCorreo(Registro siguiente) {
    }

    /**
     * (non-Javadoc)
     * Validar que la solicitud y el correo de esta no sean nulos
     * Validar que cumpla con la expresion regular
     * Validar que se registre siguiente.registrar(solicitud)
     * 
     * @see edu.ups.pap.exa.Registro#registrar(edu.ups.pap.exa.Solicitud)
     */
    @Override
    public boolean registrar(Solicitud solicitud) {
        ConfiguracionRegistro algo =ConfiguracionRegistro.obtenerInstancia();
        for(String nuevo: algo.dominiosPermitidos() ){
             
        
        private final Pattern PATCH = PATCH.compile(nuevo); 
        }
       if(solicitud == null && solicitud.correo() == null){
        return false;
       }

       

       return true;
    }
}
