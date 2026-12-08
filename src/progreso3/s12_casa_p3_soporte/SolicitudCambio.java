package progreso3.s12_casa_p3_soporte;

public class SolicitudCambio extends TareaSoporte {
    private String modulo;
    private int nivelComplejidad;

    public SolicitudCambio(String codigo, String descripcion, String modulo, int nivelComplejidad) {
        super(codigo, descripcion);
        this.modulo = modulo;
        this.nivelComplejidad = Math.max(1, Math.min(3, nivelComplejidad));
    }

    public String getModulo() {
        return modulo;
    }

    public int getNivelComplejidad() {
        return nivelComplejidad;
    }

    @Override
    public int calcularPrioridad() {
        return nivelComplejidad >= 3 ? 3 : 2;
    }

    @Override
    public double estimarHoras() {
        return nivelComplejidad * 3.0;
    }

    @Override
    public String mostrarInformacion() {
        return "[Solicitud de Cambio] " + super.mostrarInformacion()
                + " | Módulo: " + modulo
                + " | Complejidad: " + nivelComplejidad;
    }
}
