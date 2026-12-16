package progreso3.s11_guiado_interfaces_reportes;

public class ReporteJSON implements Exportable {
    private String entidad;
    private int registros;

    public ReporteJSON(String entidad, int registros) {
        this.entidad = entidad;
        this.registros = Math.max(0, registros);
    }

    public String getEntidad() {
        return entidad;
    }

    public int getRegistros() {
        return registros;
    }

    @Override
    public String exportar() {
        return "JSON: {\"entidad\": \"" + entidad + "\", \"registros\": " + registros + "}";
    }
}
