package progreso3.s13_guiado_excepciones_sprint;

import java.util.ArrayList;

public class Sprint {
    private String nombre;
    private double capacidadMaximaHoras;
    private ArrayList<Tarea> tareas;

    public Sprint(String nombre, double capacidadMaximaHoras) {
        if (capacidadMaximaHoras <= 0) {
            throw new IllegalArgumentException("La capacidad máxima debe ser mayor que cero.");
        }
        this.nombre = nombre;
        this.capacidadMaximaHoras = capacidadMaximaHoras;
        this.tareas = new ArrayList<>();
    }

    public double calcularHorasAsignadas() {
        double total = 0.0;
        for (Tarea tarea : tareas) {
            total += tarea.getHoras();
        }
        return total;
    }

    public int cantidadTareas() {
        return tareas.size();
    }

    public void agregarTarea(Tarea tarea) throws CapacidadSprintException, TareaDuplicadaException {
        if (tarea == null) {
            throw new IllegalArgumentException("La tarea no puede ser null.");
        }
        for (Tarea existente : tareas) {
            if (existente.getCodigo().equalsIgnoreCase(tarea.getCodigo())) {
                throw new TareaDuplicadaException("Ya existe una tarea con código: " + tarea.getCodigo());
            }
        }
        double nuevoTotal = calcularHorasAsignadas() + tarea.getHoras();
        if (nuevoTotal > capacidadMaximaHoras) {
            throw new CapacidadSprintException(
                    "Capacidad excedida (" + nuevoTotal + " h / " + capacidadMaximaHoras + " h)."
            );
        }
        tareas.add(tarea);
    }

    public String generarResumen() {
        StringBuilder sb = new StringBuilder("Sprint: " + nombre
                + " - Horas: " + calcularHorasAsignadas()
                + "/" + capacidadMaximaHoras
                + " | Tareas: " + tareas.size());
        for (Tarea t : tareas) {
            sb.append("\n  * ").append(t.mostrarInformacion());
        }
        return sb.toString();
    }
}
