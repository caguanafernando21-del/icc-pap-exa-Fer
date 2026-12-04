package edu.ups.pap.exa;

import java.util.Set;
import java.util.regex.Matcher;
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
        String correo = solicitud.correo();

        if(solicitud == null && solicitud.correo() == null){
            return false;
        };

            for(String nuevo: algo.dominiosPermitidos() ){
             
                Pattern pat = Pattern.compile(nuevo);
                Matcher mat = pat.matcher(correo);
                if(mat.matches()){
                    if(registrar(solicitud)){
                        return true;
                    }


                }
            }

       return true;
    }
}
