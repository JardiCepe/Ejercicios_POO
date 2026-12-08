package progreso3.s12_casa_p2_archivos;

public class ArchivoTexto extends Archivo {
    private String codificacion;

    public ArchivoTexto(String nombre, double tamanoMB, String codificacion) {
        super(nombre, tamanoMB);
        this.codificacion = codificacion;
    }

    public String getCodificacion() {
        return codificacion;
    }

    @Override
    public double calcularEspacioProcesado() {
        return getTamanoMB() * 0.40;
    }

    @Override
    public String mostrarInformacion() {
        return "[Texto] " + super.mostrarInformacion() + " | Codificación: " + codificacion;
    }
}
