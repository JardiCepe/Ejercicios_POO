package progreso3.s11_guiado_interfaces_reportes;

public class Main {
    public static void main(String[] args) {
        Exportable r1 = new ReportePDF("Resumen Mensual", 12);
        Exportable r2 = new ReporteCSV("usuarios.csv", 45, ",");
        Exportable r3 = new ReporteJSON("Pedidos", 120);
        // Desafío adicional: ReporteXML sin modificar GestorExportaciones
        Exportable r4 = new ReporteXML("Catalogo", 18);

        GestorExportaciones gestor = new GestorExportaciones();
        gestor.agregar(r1);
        gestor.agregar(r2);
        gestor.agregar(r3);
        gestor.agregar(r4);

        System.out.println("--- EXPORTACIÓN POLIMÓRFICA (" + gestor.cantidadReportes() + " reportes) ---");
        System.out.println(gestor.exportarTodos());

        Validable csvValido = new ReporteCSV("ventas.csv", 10, ";");
        Validable csvVacio = new ReporteCSV("vacio.csv", 0, ",");

        System.out.println("\n--- VALIDACIÓN DE REPORTES CSV ---");
        System.out.println("CSV válido (10 filas): " + csvValido.validar());
        System.out.println("CSV vacío (0 filas): " + csvVacio.validar());
    }
}
