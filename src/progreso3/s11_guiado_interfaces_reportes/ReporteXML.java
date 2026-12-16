package progreso3.s11_guiado_interfaces_reportes;

public class ReporteXML implements Exportable {
    private String elementoRaiz;
    private int nodos;

    public ReporteXML(String elementoRaiz, int nodos) {
        this.elementoRaiz = elementoRaiz;
        this.nodos = Math.max(0, nodos);
    }

    public String getElementoRaiz() {
        return elementoRaiz;
    }

    public int getNodos() {
        return nodos;
    }

    @Override
    public String exportar() {
        return "XML: <" + elementoRaiz + " nodos=\"" + nodos + "\"/>";
    }
}
