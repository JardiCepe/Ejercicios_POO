package progreso3.s11_guiado_interfaces_reportes;

public class ReportePDF implements Exportable {
    private String titulo;
    private int paginas;

    public ReportePDF(String titulo, int paginas) {
        this.titulo = titulo;
        this.paginas = Math.max(1, paginas);
    }

    public String getTitulo() {
        return titulo;
    }

    public int getPaginas() {
        return paginas;
    }

    @Override
    public String exportar() {
        return "PDF: " + titulo + " - Paginas: " + paginas;
    }
}
