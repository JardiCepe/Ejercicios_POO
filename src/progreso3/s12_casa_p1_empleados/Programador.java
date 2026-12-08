package progreso3.s12_casa_p1_empleados;

public class Programador extends Empleado {
    private String lenguajePrincipal;

    public Programador(String id, String nombre, double salarioBase, String lenguajePrincipal) {
        super(id, nombre, salarioBase);
        this.lenguajePrincipal = lenguajePrincipal;
    }

    public String getLenguajePrincipal() {
        return lenguajePrincipal;
    }

    @Override
    public double calcularBono() {
        return getSalarioBase() * 0.15;
    }

    @Override
    public String mostrarInformacion() {
        return "[Programador] " + super.mostrarInformacion() + " | Lenguaje: " + lenguajePrincipal;
    }
}
