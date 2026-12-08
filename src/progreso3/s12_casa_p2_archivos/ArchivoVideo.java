package progreso3.s12_casa_p2_archivos;

public class ArchivoVideo extends Archivo {
    private int duracionSegundos;

    public ArchivoVideo(String nombre, double tamanoMB, int duracionSegundos) {
        super(nombre, tamanoMB);
        this.duracionSegundos = Math.max(0, duracionSegundos);
    }

    public int getDuracionSegundos() {
        return duracionSegundos;
    }

    @Override
    public double calcularEspacioProcesado() {
        return getTamanoMB() * 0.60;
    }

    @Override
    public String mostrarInformacion() {
        return "[Video] " + super.mostrarInformacion() + " | Duración: " + duracionSegundos + " s";
    }
}
