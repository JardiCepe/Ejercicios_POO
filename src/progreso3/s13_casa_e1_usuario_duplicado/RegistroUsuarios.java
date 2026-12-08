package progreso3.s13_casa_e1_usuario_duplicado;

import java.util.ArrayList;

public class RegistroUsuarios {
    private ArrayList<Usuario> usuarios;

    public RegistroUsuarios() {
        this.usuarios = new ArrayList<>();
    }

    public Usuario buscar(String username) {
        if (username == null) {
            return null;
        }
        for (Usuario u : usuarios) {
            if (u.getUsername().equalsIgnoreCase(username.trim())) {
                return u;
            }
        }
        return null;
    }

    public void agregarUsuario(Usuario usuario) throws UsuarioDuplicadoException, CorreoDuplicadoException {
        if (usuario == null) {
            throw new IllegalArgumentException("El usuario no puede ser null.");
        }
        if (buscar(usuario.getUsername()) != null) {
            throw new UsuarioDuplicadoException("El username '" + usuario.getUsername() + "' ya está registrado.");
        }
        for (Usuario u : usuarios) {
            if (u.getCorreo().equalsIgnoreCase(usuario.getCorreo())) {
                throw new CorreoDuplicadoException("El correo '" + usuario.getCorreo() + "' ya está registrado.");
            }
        }
        usuarios.add(usuario);
    }

    public int cantidadUsuarios() {
        return usuarios.size();
    }

    public String generarListado() {
        if (usuarios.isEmpty()) {
            return "No hay usuarios registrados.";
        }
        StringBuilder sb = new StringBuilder("Usuarios registrados (" + usuarios.size() + "):\n");
        for (Usuario u : usuarios) {
            sb.append("- ").append(u.mostrarInformacion()).append("\n");
        }
        return sb.toString().trim();
    }
}
