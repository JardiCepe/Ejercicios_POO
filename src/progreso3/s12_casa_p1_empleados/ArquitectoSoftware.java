package progreso3.s12_casa_p1_empleados;

public class ArquitectoSoftware extends Empleado {
    private int proyectosACargo;

    public ArquitectoSoftware(String id, String nombre, double salarioBase, int proyectosACargo) {
        super(id, nombre, salarioBase);
        this.proyectosACargo = Math.max(0, proyectosACargo);
    }

    public int getProyectosACargo() {
        return proyectosACargo;
    }

    @Override
    public double calcularBono() {
        return (getSalarioBase() * 0.20) + (proyectosACargo * 150.0);
    }

    @Override
    public String mostrarInformacion() {
        return "[Arquitecto de Software] " + super.mostrarInformacion() + " | Proyectos a cargo: " + proyectosACargo;
    }
}
