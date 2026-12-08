package progreso3.s12_casa_p2_archivos;

public abstract class Archivo {
    private String nombre;
    private double tamanoMB;

    public Archivo(String nombre, double tamanoMB) {
        this.nombre = nombre;
        this.tamanoMB = Math.max(0.0, tamanoMB);
    }

    public String getNombre() {
        return nombre;
    }

    public double getTamanoMB() {
        return tamanoMB;
    }

    public abstract double calcularEspacioProcesado();

    public String mostrarInformacion() {
        return nombre
                + " | Original: " + tamanoMB + " MB"
                + " | Procesado: " + calcularEspacioProcesado() + " MB";
    }
}
