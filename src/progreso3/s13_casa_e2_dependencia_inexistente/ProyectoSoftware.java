package progreso3.s13_casa_e2_dependencia_inexistente;

import java.util.ArrayList;

public class ProyectoSoftware {
    private String nombre;
    private ArrayList<Modulo> modulos;

    public ProyectoSoftware(String nombre) {
        this.nombre = nombre;
        this.modulos = new ArrayList<>();
    }

    public void registrarModulo(Modulo modulo) {
        if (modulo != null) {
            modulos.add(modulo);
        }
    }

    public Modulo obtenerModulo(String nombre) throws ModuloNoEncontradoException {
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new ModuloNoEncontradoException("Nombre de módulo inválido.");
        }
        for (Modulo m : modulos) {
            if (m.getNombre().equalsIgnoreCase(nombre.trim())) {
                return m;
            }
        }
        throw new ModuloNoEncontradoException("Módulo no encontrado: " + nombre);
    }

    public void agregarDependencia(String nombreOrigen, String nombreDestino)
            throws ModuloNoEncontradoException, DependenciaPropiaException {
        Modulo origen = obtenerModulo(nombreOrigen);
        Modulo destino = obtenerModulo(nombreDestino);
        if (origen == destino) {
            throw new DependenciaPropiaException(
                    "Un módulo no puede depender de sí mismo: " + origen.getNombre()
            );
        }
        origen.agregarDependencia(destino);
    }

    public String generarResumen() {
        if (modulos.isEmpty()) {
            return "El proyecto \"" + nombre + "\" no tiene módulos registrados.";
        }
        StringBuilder sb = new StringBuilder("Dependencias del proyecto \"" + nombre + "\":\n");
        for (Modulo m : modulos) {
            sb.append("- ").append(m.mostrarInformacion()).append("\n");
        }
        return sb.toString().trim();
    }
}
