package progreso3.s13_guiado_excepciones_sprint;

public class Main {
    public static void main(String[] args) {
        Sprint sprint = new Sprint("Sprint 5", 20);

        System.out.println("--- PRUEBAS GUIADAS DE EXCEPCIONES: SPRINT ---");
        try {
            sprint.agregarTarea(new Tarea("T1", "Login", 8));
            sprint.agregarTarea(new Tarea("T2", "Reportes", 10));
            System.out.println("Tareas válidas agregadas correctamente.");

            // Intento que excede la capacidad (18 + 5 > 20)
            sprint.agregarTarea(new Tarea("T3", "Integración pagos", 5));
        } catch (CapacidadSprintException e) {
            System.out.println("Tarea rechazada por capacidad: " + e.getMessage());
        } catch (TareaDuplicadaException e) {
            System.out.println("Tarea rechazada por duplicado: " + e.getMessage());
        } catch (IllegalArgumentException e) {
            System.out.println("Dato inválido: " + e.getMessage());
        } finally {
            System.out.println("Revisión de capacidad finalizada. Tareas en sprint: " + sprint.cantidadTareas());
        }

        // Prueba del desafío: código duplicado
        try {
            sprint.agregarTarea(new Tarea("T1", "Login v2", 2));
        } catch (CapacidadSprintException | TareaDuplicadaException e) {
            System.out.println("Desafío duplicado capturado: " + e.getMessage());
        }

        // Prueba de validación de argumento: horas negativas
        try {
            sprint.agregarTarea(new Tarea("T4", "Pruebas negativas", -2));
        } catch (IllegalArgumentException e) {
            System.out.println("Argumento inválido capturado: " + e.getMessage());
        } catch (CapacidadSprintException | TareaDuplicadaException e) {
            System.out.println("Error de sprint: " + e.getMessage());
        } finally {
            System.out.println("\n--- ESTADO FINAL DEL SPRINT ---");
            System.out.println(sprint.generarResumen());
        }
    }
}
