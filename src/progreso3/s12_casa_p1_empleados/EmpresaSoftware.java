package progreso3.s12_casa_p1_empleados;

import java.util.ArrayList;

public class EmpresaSoftware {
    private String nombre;
    private ArrayList<Empleado> empleados;

    public EmpresaSoftware(String nombre) {
        this.nombre = nombre;
        this.empleados = new ArrayList<>();
    }

    public String getNombre() {
        return nombre;
    }

    public void agregarEmpleado(Empleado empleado) {
        if (empleado != null) {
            empleados.add(empleado);
        }
    }

    public double calcularTotalBonos() {
        double total = 0.0;
        for (Empleado e : empleados) {
            total += e.calcularBono();
        }
        return total;
    }

    public String generarResumen() {
        if (empleados.isEmpty()) {
            return "La empresa \"" + nombre + "\" no tiene empleados registrados.";
        }
        StringBuilder sb = new StringBuilder("Resumen de empleados - \"" + nombre + "\":\n");
        for (Empleado e : empleados) {
            sb.append("- ").append(e.mostrarInformacion()).append("\n");
        }
        sb.append("Total de bonos a pagar: $").append(calcularTotalBonos());
        return sb.toString();
    }
}
