package progreso3.s12_casa_p3_soporte;

public class Main {
    public static void main(String[] args) {
        TareaSoporte t1 = new Incidente("INC-01", "Caída de base de datos en producción", "Facturación", true);
        TareaSoporte t2 = new SolicitudCambio("CAM-02", "Agregar filtro por fecha en reportes", "Reportes", 2);
        TareaSoporte t3 = new Consulta("CON-03", "Duda sobre restablecimiento de contraseña", "Chat");
        TareaSoporte t4 = new Incidente("INC-04", "Lentitud en módulo de inventario", "Inventario", false);

        MesaAyuda mesa = new MesaAyuda("Soporte TI Central");
        mesa.registrarTarea(t1);
        mesa.registrarTarea(t2);
        mesa.registrarTarea(t3);
        mesa.registrarTarea(t4);

        System.out.println("--- COMPARACIÓN DE PRIORIDADES Y HORAS ---");
        System.out.println(t1.getCodigo() + " -> Prioridad: " + t1.calcularPrioridad() + " | Horas: " + t1.estimarHoras());
        System.out.println(t2.getCodigo() + " -> Prioridad: " + t2.calcularPrioridad() + " | Horas: " + t2.estimarHoras());
        System.out.println(t3.getCodigo() + " -> Prioridad: " + t3.calcularPrioridad() + " | Horas: " + t3.estimarHoras());
        System.out.println(t4.getCodigo() + " -> Prioridad: " + t4.calcularPrioridad() + " | Horas: " + t4.estimarHoras());

        System.out.println("\n--- REPORTE POLIMÓRFICO MESA DE AYUDA ---");
        System.out.println(mesa.generarReporte());

        System.out.println("\n--- DESAFÍO: TAREA CON MAYOR PRIORIDAD ---");
        TareaSoporte prioritaria = mesa.obtenerTareaMayorPrioridad();
        if (prioritaria != null) {
            System.out.println(prioritaria.mostrarInformacion());
        }
    }
}
