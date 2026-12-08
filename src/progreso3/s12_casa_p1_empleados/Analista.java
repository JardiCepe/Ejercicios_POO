package progreso3.s12_casa_p1_empleados;

public class Analista extends Empleado {
    private String especialidad;

    public Analista(String id, String nombre, double salarioBase, String especialidad) {
        super(id, nombre, salarioBase);
        this.especialidad = especialidad;
    }

    public String getEspecialidad() {
        return especialidad;
    }

    @Override
    public double calcularBono() {
        return getSalarioBase() * 0.12;
    }

    @Override
    public String mostrarInformacion() {
        return "[Analista] " + super.mostrarInformacion() + " | Especialidad: " + especialidad;
    }
}
