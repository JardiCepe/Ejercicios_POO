package progreso3.s12_casa_p3_soporte;

public class Incidente extends TareaSoporte {
    private String sistemaAfectado;
    private boolean critico;

    public Incidente(String codigo, String descripcion, String sistemaAfectado, boolean critico) {
        super(codigo, descripcion);
        this.sistemaAfectado = sistemaAfectado;
        this.critico = critico;
    }

    public String getSistemaAfectado() {
        return sistemaAfectado;
    }

    public boolean isCritico() {
        return critico;
    }

    @Override
    public int calcularPrioridad() {
        return critico ? 5 : 4;
    }

    @Override
    public double estimarHoras() {
        return critico ? 4.5 : 2.5;
    }

    @Override
    public String mostrarInformacion() {
        return "[Incidente] " + super.mostrarInformacion()
                + " | Sistema: " + sistemaAfectado
                + " | Crítico: " + (critico ? "Sí" : "No");
    }
}
