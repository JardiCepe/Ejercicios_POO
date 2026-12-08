package progreso3.s12_guiado_polimorfismo_notificaciones;

public abstract class Notificacion {
    private String destinatario;
    private String mensaje;

    public Notificacion(String destinatario, String mensaje) {
        this.destinatario = destinatario;
        this.mensaje = mensaje;
    }

    public String getDestinatario() {
        return destinatario;
    }

    public String getMensaje() {
        return mensaje;
    }

    public abstract String enviar();

    public String mostrarInformacion() {
        return "Para: " + destinatario + " - Mensaje: " + mensaje;
    }
}
