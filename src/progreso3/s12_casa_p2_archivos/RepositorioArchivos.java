package progreso3.s12_casa_p2_archivos;

import java.util.ArrayList;

public class RepositorioArchivos {
    private String nombre;
    private ArrayList<Archivo> archivos;

    public RepositorioArchivos(String nombre) {
        this.nombre = nombre;
        this.archivos = new ArrayList<>();
    }

    public String getNombre() {
        return nombre;
    }

    public void agregarArchivo(Archivo archivo) {
        if (archivo != null) {
            archivos.add(archivo);
        }
    }

    public double calcularTotalProcesado() {
        double total = 0.0;
        for (Archivo a : archivos) {
            total += a.calcularEspacioProcesado();
        }
        return total;
    }

    public Archivo obtenerArchivoMayorEspacioProcesado() {
        if (archivos.isEmpty()) {
            return null;
        }
        Archivo mayor = archivos.get(0);
        for (int i = 1; i < archivos.size(); i++) {
            Archivo actual = archivos.get(i);
            if (actual.calcularEspacioProcesado() > mayor.calcularEspacioProcesado()) {
                mayor = actual;
            }
        }
        return mayor;
    }

    public String generarReporte() {
        if (archivos.isEmpty()) {
            return "El repositorio \"" + nombre + "\" está vacío.";
        }
        StringBuilder sb = new StringBuilder("Reporte de archivos - \"" + nombre + "\":\n");
        for (Archivo a : archivos) {
            sb.append("- ").append(a.mostrarInformacion()).append("\n");
        }
        sb.append("Espacio total procesado: ").append(calcularTotalProcesado()).append(" MB");
        return sb.toString();
    }
}
