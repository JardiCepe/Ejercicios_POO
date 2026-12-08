package progreso3.s12_casa_p3_soporte;

public class Consulta extends TareaSoporte {
    private String canal;

    public Consulta(String codigo, String descripcion, String canal) {
        super(codigo, descripcion);
        this.canal = canal;
    }

    public String getCanal() {
        return canal;
    }

    @Override
    public int calcularPrioridad() {
        return 1;
    }

    @Override
    public double estimarHoras() {
        return 0.5;
    }

    @Override
    public String mostrarInformacion() {
        return "[Consulta] " + super.mostrarInformacion() + " | Canal: " + canal;
    }
}
