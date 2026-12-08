package progreso3.s12_guiado_polimorfismo_notificaciones;

public class NotificacionSMS extends Notificacion {
    private String numeroRemitente;

    public NotificacionSMS(String destinatario, String mensaje, String numeroRemitente) {
        super(destinatario, mensaje);
        this.numeroRemitente = numeroRemitente;
    }

    public String getNumeroRemitente() {
        return numeroRemitente;
    }

    @Override
    public String enviar() {
        return "[SMS] Enviando al " + getDestinatario()
                + " desde " + numeroRemitente
                + " | Texto: " + getMensaje();
    }
}
