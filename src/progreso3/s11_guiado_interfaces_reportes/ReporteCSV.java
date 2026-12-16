package progreso3.s11_guiado_interfaces_reportes;

public class ReporteCSV implements Exportable, Validable {
    private String nombreArchivo;
    private int filas;
    private String separador;

    public ReporteCSV(String nombreArchivo, int filas, String separador) {
        this.nombreArchivo = nombreArchivo;
        this.filas = Math.max(0, filas);
        this.separador = separador;
    }

    public String getNombreArchivo() {
        return nombreArchivo;
    }

    public int getFilas() {
        return filas;
    }

    public String getSeparador() {
        return separador;
    }

    @Override
    public boolean validar() {
        return nombreArchivo != null && !nombreArchivo.trim().isEmpty() && filas > 0;
    }

    @Override
    public String exportar() {
        return "CSV: " + nombreArchivo + " - Filas: " + filas + " - Separador: '" + separador + "'";
    }
}
