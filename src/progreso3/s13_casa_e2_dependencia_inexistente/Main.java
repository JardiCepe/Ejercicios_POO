package progreso3.s13_casa_e2_dependencia_inexistente;

public class Main {
    public static void main(String[] args) {
        ProyectoSoftware proyecto = new ProyectoSoftware("Sistema Académico");
        proyecto.registrarModulo(new Modulo("Autenticacion"));
        proyecto.registrarModulo(new Modulo("BaseDatos"));
        proyecto.registrarModulo(new Modulo("Reportes"));

        System.out.println("--- SW-E2: DEPENDENCIA INEXISTENTE ---");
        // Caso válido: ambos módulos existen
        try {
            proyecto.agregarDependencia("Autenticacion", "BaseDatos");
            proyecto.agregarDependencia("Reportes", "BaseDatos");
            System.out.println("Dependencias válidas registradas.");
        } catch (ModuloNoEncontradoException | DependenciaPropiaException e) {
            System.out.println("Error: " + e.getMessage());
        }

        // Caso destino inexistente
        try {
            proyecto.agregarDependencia("Reportes", "Pagos");
        } catch (ModuloNoEncontradoException | DependenciaPropiaException e) {
            System.out.println("Dependencia rechazada: " + e.getMessage());
        }

        // Desafío: dependencia de un módulo consigo mismo
        try {
            proyecto.agregarDependencia("BaseDatos", "BaseDatos");
        } catch (ModuloNoEncontradoException | DependenciaPropiaException e) {
            System.out.println("Desafío autodependencia rechazada: " + e.getMessage());
        } finally {
            System.out.println("\n--- RESUMEN FINAL DE MÓDULOS ---");
            System.out.println(proyecto.generarResumen());
        }
    }
}
