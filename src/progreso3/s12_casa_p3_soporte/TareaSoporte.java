package progreso3.s12_casa_p3_soporte;

public abstract class TareaSoporte {
    private String codigo;
    private String descripcion;

    public TareaSoporte(String codigo, String descripcion) {
        this.codigo = codigo;
        this.descripcion = descripcion;
    }

    public String getCodigo() {
        return codigo;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public abstract int calcularPrioridad();

    public abstract double estimarHoras();

    public String mostrarInformacion() {
        return codigo
                + " | " + descripcion
                + " | Prioridad: " + calcularPrioridad()
                + " | Horas estimadas: " + estimarHoras() + " h";
    }
}
