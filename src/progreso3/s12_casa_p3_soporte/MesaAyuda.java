package progreso3.s12_casa_p3_soporte;

import java.util.ArrayList;

public class MesaAyuda {
    private String nombre;
    private ArrayList<TareaSoporte> tareas;

    public MesaAyuda(String nombre) {
        this.nombre = nombre;
        this.tareas = new ArrayList<>();
    }

    public String getNombre() {
        return nombre;
    }

    public void registrarTarea(TareaSoporte tarea) {
        if (tarea != null) {
            tareas.add(tarea);
        }
    }

    public double calcularHorasTotales() {
        double total = 0.0;
        for (TareaSoporte t : tareas) {
            total += t.estimarHoras();
        }
        return total;
    }

    public TareaSoporte obtenerTareaMayorPrioridad() {
        if (tareas.isEmpty()) {
            return null;
        }
        TareaSoporte mayor = tareas.get(0);
        for (int i = 1; i < tareas.size(); i++) {
            TareaSoporte actual = tareas.get(i);
            if (actual.calcularPrioridad() > mayor.calcularPrioridad()) {
                mayor = actual;
            }
        }
        return mayor;
    }

    public String generarReporte() {
        if (tareas.isEmpty()) {
            return "La mesa de ayuda \"" + nombre + "\" no tiene tareas registradas.";
        }
        StringBuilder sb = new StringBuilder("Reporte de soporte - \"" + nombre + "\":\n");
        for (TareaSoporte t : tareas) {
            sb.append("- ").append(t.mostrarInformacion()).append("\n");
        }
        sb.append("Horas totales estimadas: ").append(calcularHorasTotales()).append(" h");
        return sb.toString();
    }
}
