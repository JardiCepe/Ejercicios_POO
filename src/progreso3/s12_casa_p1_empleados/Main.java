package progreso3.s12_casa_p1_empleados;

public class Main {
    public static void main(String[] args) {
        Empleado e1 = new Programador("EMP-01", "Carlos", 2000.0, "Java");
        Empleado e2 = new Tester("EMP-02", "Lucía", 1600.0, "Selenium");
        Empleado e3 = new Analista("EMP-03", "Sofía", 1800.0, "Requerimientos");
        // Desafío adicional: nueva subclase sin modificar EmpresaSoftware
        Empleado e4 = new ArquitectoSoftware("EMP-04", "Andrés", 3000.0, 3);

        EmpresaSoftware empresa = new EmpresaSoftware("InnovaSoft");
        empresa.agregarEmpleado(e1);
        empresa.agregarEmpleado(e2);
        empresa.agregarEmpleado(e3);
        empresa.agregarEmpleado(e4);

        System.out.println("--- COMPARACIÓN DE BONOS INDIVIDUALES ---");
        System.out.println(e1.getNombre() + " -> Bono: $" + e1.calcularBono() + " | Total: $" + e1.calcularPagoTotal());
        System.out.println(e2.getNombre() + " -> Bono: $" + e2.calcularBono() + " | Total: $" + e2.calcularPagoTotal());
        System.out.println(e3.getNombre() + " -> Bono: $" + e3.calcularBono() + " | Total: $" + e3.calcularPagoTotal());
        System.out.println(e4.getNombre() + " -> Bono: $" + e4.calcularBono() + " | Total: $" + e4.calcularPagoTotal());

        System.out.println("\n--- RESUMEN POLIMÓRFICO DE NÓMINA ---");
        System.out.println(empresa.generarResumen());
    }
}
