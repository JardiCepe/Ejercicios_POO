package progreso3.s12_guiado_polimorfismo_notificaciones;

public class Main {
    public static void main(String[] args) {
        Notificacion n1 = new NotificacionEmail("ana@correo.com", "Entrega aprobada", "Resultado");
        Notificacion n2 = new NotificacionSMS("0999999999", "Codigo: 1234", "Sistema");
        Notificacion n3 = new NotificacionPush("usuario01", "Nueva version disponible", "AppMovil");

        GestorNotificaciones gestor = new GestorNotificaciones();
        gestor.agregar(n1);
        gestor.agregar(n2);
        gestor.agregar(n3);

        System.out.println("--- PREVISUALIZACIÓN (" + gestor.contarNotificaciones() + " notificaciones) ---");
        System.out.println(gestor.previsualizarTodas());

        System.out.println("\n--- ENVÍO POLIMÓRFICO ---");
        System.out.println(gestor.enviarTodas());
    }
}
