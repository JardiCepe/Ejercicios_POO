package progreso1.s04_casa_sw3_2_instancias_aplicacion;

public class Main {
    public static void main(String[] args) {
        Aplicacion app1 = new Aplicacion("SistemaVentas", "1.0");
        Aplicacion app2 = new Aplicacion("GestorInventario", "2.3");
        Aplicacion app3 = new Aplicacion("PortalClientes", "1.5");

        app1.iniciar();
        app2.iniciar();
        app2.cerrar();

        System.out.println("--- PRÁCTICA SW3.2: INSTANCIAS DE APLICACIÓN ---");
        System.out.println(app1.mostrarEstado());
        System.out.println(app2.mostrarEstado());
        System.out.println(app3.mostrarEstado());
        System.out.println("Total de aplicaciones: " + Aplicacion.getTotalAplicaciones());
    }
}
