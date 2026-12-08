package progreso1.s03_casa_sw2_3_servicio;

public class Main {
    public static void main(String[] args) {
        Servicio s1 = new Servicio();
        s1.setNombre("API Autenticación");
        s1.setPuerto(8080);
        s1.setCantidadPeticiones(-10); // inválido, mantiene 0

        s1.iniciar();
        s1.registrarPeticion();
        s1.registrarPeticion();
        s1.registrarPeticion();

        Servicio s2 = new Servicio();
        s2.setNombre("Microservicio Pagos");
        s2.setPuerto(0); // inválido, no se asigna
        s2.setPuerto(8443);
        s2.registrarPeticion(); // inactivo, no registra

        System.out.println("--- PRÁCTICA SW2.3: SERVICIO DE SOFTWARE ---");
        System.out.println(s1.mostrarEstado());
        System.out.println(s2.mostrarEstado());

        s1.detener();
        s2.iniciar();
        s2.registrarPeticion();

        System.out.println("\n--- ESTADO FINAL ---");
        System.out.println(s1.mostrarEstado());
        System.out.println(s2.mostrarEstado());
    }
}
