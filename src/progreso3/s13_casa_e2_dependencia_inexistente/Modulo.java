package progreso3.s13_casa_e2_dependencia_inexistente;

import java.util.ArrayList;

public class Modulo {
    private String nombre;
    private ArrayList<Modulo> dependencias;

    public Modulo(String nombre) {
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre del módulo no puede estar vacío.");
        }
        this.nombre = nombre.trim();
        this.dependencias = new ArrayList<>();
    }

    public String getNombre() {
        return nombre;
    }

    public ArrayList<Modulo> getDependencias() {
        return dependencias;
    }

    public void agregarDependencia(Modulo destino) {
        if (destino != null && !dependencias.contains(destino)) {
            dependencias.add(destino);
        }
    }

    public String mostrarInformacion() {
        if (dependencias.isEmpty()) {
            return nombre + " -> sin dependencias";
        }
        StringBuilder sb = new StringBuilder(nombre + " -> depende de: ");
        for (int i = 0; i < dependencias.size(); i++) {
            if (i > 0) {
                sb.append(", ");
            }
            sb.append(dependencias.get(i).getNombre());
        }
        return sb.toString();
    }
}
