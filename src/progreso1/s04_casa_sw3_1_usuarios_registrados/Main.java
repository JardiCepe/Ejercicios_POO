package progreso1.s04_casa_sw3_1_usuarios_registrados;

public class Main {
    public static void main(String[] args) {
        Usuario u1 = new Usuario("jperez", "jperez@correo.com");
        Usuario u2 = new Usuario("mgarcia", "mgarcia@correo.com");
        Usuario u3 = new Usuario("clopez", "clopez@correo.com");
        Usuario u4 = new Usuario("atorres", "atorres@correo.com");

        System.out.println("--- PRÁCTICA SW3.1: USUARIOS REGISTRADOS ---");
        System.out.println(u1.mostrarInformacion());
        System.out.println(u2.mostrarInformacion());
        System.out.println(u3.mostrarInformacion());
        System.out.println(u4.mostrarInformacion());
        System.out.println("Total de usuarios: " + Usuario.getTotalUsuarios());
    }
}
