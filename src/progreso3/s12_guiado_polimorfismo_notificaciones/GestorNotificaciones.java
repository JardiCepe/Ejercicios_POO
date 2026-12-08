package progreso3.s12_guiado_polimorfismo_notificaciones;

import java.util.ArrayList;

public class GestorNotificaciones {
    private ArrayList<Notificacion> notificaciones;

    public GestorNotificaciones() {
        this.notificaciones = new ArrayList<>();
    }

    public void agregar(Notificacion notificacion) {
        if (notificacion != null) {
            notificaciones.add(notificacion);
        }
    }

    public int contarNotificaciones() {
        return notificaciones.size();
    }

    public String previsualizarTodas() {
        if (notificaciones.isEmpty()) {
            return "No hay notificaciones para previsualizar.";
        }
        StringBuilder sb = new StringBuilder();
        for (Notificacion n : notificaciones) {
            sb.append(n.mostrarInformacion()).append("\n");
        }
        return sb.toString().trim();
    }

    public String enviarTodas() {
        if (notificaciones.isEmpty()) {
            return "No hay notificaciones para enviar.";
        }
        StringBuilder sb = new StringBuilder();
        for (Notificacion n : notificaciones) {
            sb.append(n.enviar()).append("\n");
        }
        return sb.toString().trim();
    }
}
