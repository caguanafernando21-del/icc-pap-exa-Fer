package edu.ups.pap.exa;

public final class RegistroBase implements Registro {

    public RegistroBase() {
    }

    @Override
    public boolean registrar(Solicitud solicitud) {
        if (solicitud.correo().isBlank() && solicitud.correo() == null)
            return false;
        return true;
    }
}
