package progreso3.s12_casa_p1_empleados;

public abstract class Empleado {
    private String id;
    private String nombre;
    private double salarioBase;

    public Empleado(String id, String nombre, double salarioBase) {
        this.id = id;
        this.nombre = nombre;
        this.salarioBase = Math.max(0.0, salarioBase);
    }

    public String getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public double getSalarioBase() {
        return salarioBase;
    }

    public abstract double calcularBono();

    public double calcularPagoTotal() {
        return salarioBase + calcularBono();
    }

    public String mostrarInformacion() {
        return "ID: " + id
                + " | Nombre: " + nombre
                + " | Salario Base: $" + salarioBase
                + " | Bono: $" + calcularBono()
                + " | Pago Total: $" + calcularPagoTotal();
    }
}
