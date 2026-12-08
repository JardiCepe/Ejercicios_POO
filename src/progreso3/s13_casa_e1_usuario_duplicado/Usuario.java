package progreso3.s13_casa_e1_usuario_duplicado;

public class Usuario {
    private String username;
    private String correo;

    public Usuario(String username, String correo) {
        if (username == null || username.trim().isEmpty()) {
            throw new IllegalArgumentException("El username no puede estar vacío.");
        }
        if (correo == null || correo.trim().isEmpty()) {
            throw new IllegalArgumentException("El correo no puede estar vacío.");
        }
        this.username = username.trim();
        this.correo = correo.trim();
    }

    public String getUsername() {
        return username;
    }

    public String getCorreo() {
        return correo;
    }

    public String mostrarInformacion() {
        return username + " (" + correo + ")";
    }
}
