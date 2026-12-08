package progreso1.s03_casa_sw2_1_usuario;

public class Main {
    public static void main(String[] args) {
        Usuario u1 = new Usuario();
        u1.setUsername("carlos.dev");
        u1.setCorreo("carlos@software.com");
        u1.setNivel(3);
        u1.activar();

        Usuario u2 = new Usuario();
        u2.setUsername("lucia.qa");
        u2.setCorreo("lucia@software.com");
        u2.setNivel(-5); // inválido, se mantiene en 0
        u2.setUsername(""); // inválido, no se asigna

        System.out.println("--- PRÁCTICA SW2.1: USUARIO DEL SISTEMA ---");
        System.out.println(u1.mostrarEstado());
        System.out.println(u2.mostrarEstado());

        u1.desactivar();
        u2.setNivel(2);
        u2.activar();

        System.out.println("\n--- DESPUÉS DE ACTUALIZACIONES ---");
        System.out.println(u1.mostrarEstado());
        System.out.println(u2.mostrarEstado());
    }
}
