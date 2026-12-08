package progreso3.s13_casa_e1_usuario_duplicado;

public class Main {
    public static void main(String[] args) {
        RegistroUsuarios registro = new RegistroUsuarios();

        System.out.println("--- SW-E1: USUARIO DUPLICADO ---");
        try {
            registro.agregarUsuario(new Usuario("jperez", "jperez@software.com"));
            registro.agregarUsuario(new Usuario("mgarcia", "mgarcia@software.com"));
            System.out.println("Usuarios iniciales agregados. Total: " + registro.cantidadUsuarios());
        } catch (UsuarioDuplicadoException | CorreoDuplicadoException e) {
            System.out.println("Error al registrar: " + e.getMessage());
        }

        // Intento con mismo username
        try {
            registro.agregarUsuario(new Usuario("jperez", "otro@software.com"));
        } catch (UsuarioDuplicadoException | CorreoDuplicadoException e) {
            System.out.println("Duplicado de username rechazado: " + e.getMessage());
        }

        // Desafío: intento con mismo correo
        try {
            registro.agregarUsuario(new Usuario("nuevo_user", "mgarcia@software.com"));
        } catch (UsuarioDuplicadoException | CorreoDuplicadoException e) {
            System.out.println("Duplicado de correo rechazado: " + e.getMessage());
        }

        // Intento con username vacío
        try {
            registro.agregarUsuario(new Usuario("   ", "vacio@software.com"));
        } catch (IllegalArgumentException e) {
            System.out.println("Validación de argumento: " + e.getMessage());
        } catch (UsuarioDuplicadoException | CorreoDuplicadoException e) {
            System.out.println("Error: " + e.getMessage());
        } finally {
            System.out.println("\nCantidad final (sin cambios por errores): " + registro.cantidadUsuarios());
            System.out.println(registro.generarListado());
        }
    }
}
