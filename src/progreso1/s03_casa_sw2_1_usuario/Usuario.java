package progreso1.s03_casa_sw2_1_usuario;

public class Usuario {
    private String username;
    private String correo;
    private int nivel;
    private boolean activo;

    public String getUsername() {
        return this.username;
    }

    public void setUsername(String username) {
        if (username != null && !username.trim().isEmpty()) {
            this.username = username.trim();
        }
    }

    public String getCorreo() {
        return this.correo;
    }

    public void setCorreo(String correo) {
        if (correo != null && !correo.trim().isEmpty()) {
            this.correo = correo.trim();
        }
    }

    public int getNivel() {
        return this.nivel;
    }

    public void setNivel(int nivel) {
        if (nivel >= 0) {
            this.nivel = nivel;
        }
    }

    public boolean isActivo() {
        return this.activo;
    }

    public void setActivo(boolean activo) {
        this.activo = activo;
    }

    public void activar() {
        this.activo = true;
    }

    public void desactivar() {
        this.activo = false;
    }

    public String mostrarEstado() {
        return "Usuario: " + this.username
                + " | Correo: " + this.correo
                + " | Nivel: " + this.nivel
                + " | Activo: " + this.activo;
    }
}
