package edu.ups.pap.exa;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

public final class ServicioRegistro implements Registro {
    private final List<OyenteRegistro> intentos = new ArrayList<>();

    public ServicioRegistro(Registro registro) {
        Solicitud solicitud = new Solicitud();

    }

    public void suscribir(OyenteRegistro oyente) {

        intentos.add(oyente);

    }

    public void desuscribir(OyenteRegistro oyente) {
        intentos.remove(oyente);
    }

    @Override
    public boolean registrar(Solicitud solicitud) {

        return false;
    }
}
