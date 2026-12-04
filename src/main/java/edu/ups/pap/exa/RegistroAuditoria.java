package edu.ups.pap.exa;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.function.Consumer;

public final class RegistroAuditoria implements Registro {
    // private final Registro siguiente;
    private final List<Consumer<Intento>> intentos = new ArrayList<>();

    public RegistroAuditoria(Registro siguiente) {
        Consumer<Intento> auditoria = cambio -> {
            System.out.printf("[AUDITORÍA] ",
                    cambio.codigo()

            );

        };
    }

    @Override
    public boolean registrar(Solicitud solicitud) {
        // TODO
        return false;
    }

    public List<Intento> historial() {
        // TODO: return List.copyOf(intentos);
        return null;
    }
}
