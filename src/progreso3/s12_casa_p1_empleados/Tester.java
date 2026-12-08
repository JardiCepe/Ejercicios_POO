package progreso3.s12_casa_p1_empleados;

public class Tester extends Empleado {
    private String herramientaPruebas;

    public Tester(String id, String nombre, double salarioBase, String herramientaPruebas) {
        super(id, nombre, salarioBase);
        this.herramientaPruebas = herramientaPruebas;
    }

    public String getHerramientaPruebas() {
        return herramientaPruebas;
    }

    @Override
    public double calcularBono() {
        return getSalarioBase() * 0.10;
    }

    @Override
    public String mostrarInformacion() {
        return "[Tester] " + super.mostrarInformacion() + " | Herramienta: " + herramientaPruebas;
    }
}
