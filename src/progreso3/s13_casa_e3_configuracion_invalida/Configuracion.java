package progreso3.s13_casa_e3_configuracion_invalida;

public class Configuracion {
    private String entorno;
    private int versionJava;
    private int memoriaMB;

    public Configuracion(String entorno, int versionJava, int memoriaMB) {
        if (entorno == null || entorno.trim().isEmpty()) {
            throw new IllegalArgumentException("El entorno no puede estar vacío.");
        }
        if (versionJava <= 0) {
            throw new IllegalArgumentException("La versión de Java debe ser positiva: " + versionJava);
        }
        if (memoriaMB <= 0) {
            throw new IllegalArgumentException("La memoria en MB debe ser mayor que cero: " + memoriaMB);
        }
        this.entorno = entorno.trim().toUpperCase();
        this.versionJava = versionJava;
        this.memoriaMB = memoriaMB;
    }

    public String getEntorno() {
        return entorno;
    }

    public int getVersionJava() {
        return versionJava;
    }

    public int getMemoriaMB() {
        return memoriaMB;
    }

    public String mostrarInformacion() {
        return "Entorno: " + entorno + " | Java: " + versionJava + " | Memoria: " + memoriaMB + " MB";
    }
}
