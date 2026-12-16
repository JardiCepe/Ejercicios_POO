package progreso3.s11_guiado_interfaces_reportes;

import java.util.ArrayList;

public class GestorExportaciones {
    private ArrayList<Exportable> reportes;

    public GestorExportaciones() {
        this.reportes = new ArrayList<>();
    }

    public void agregar(Exportable reporte) {
        if (reporte != null) {
            reportes.add(reporte);
        }
    }

    public int cantidadReportes() {
        return reportes.size();
    }

    public String exportarTodos() {
        if (reportes.isEmpty()) {
            return "No hay reportes para exportar.";
        }
        StringBuilder sb = new StringBuilder();
        for (Exportable e : reportes) {
            sb.append(e.exportar()).append("\n");
        }
        return sb.toString().trim();
    }
}
