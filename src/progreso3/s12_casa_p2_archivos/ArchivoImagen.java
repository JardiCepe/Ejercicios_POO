package progreso3.s12_casa_p2_archivos;

public class ArchivoImagen extends Archivo {
    private String resolucion;

    public ArchivoImagen(String nombre, double tamanoMB, String resolucion) {
        super(nombre, tamanoMB);
        this.resolucion = resolucion;
    }

    public String getResolucion() {
        return resolucion;
    }

    @Override
    public double calcularEspacioProcesado() {
        return getTamanoMB() * 0.75;
    }

    @Override
    public String mostrarInformacion() {
        return "[Imagen] " + super.mostrarInformacion() + " | Resolución: " + resolucion;
    }
}
