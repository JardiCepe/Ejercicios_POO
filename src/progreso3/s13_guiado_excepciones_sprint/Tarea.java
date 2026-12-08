package progreso3.s13_guiado_excepciones_sprint;

public class Tarea {
    private String codigo;
    private String titulo;
    private double horas;

    public Tarea(String codigo, String titulo, double horas) {
        if (codigo == null || codigo.trim().isEmpty()) {
            throw new IllegalArgumentException("El código de la tarea no puede estar vacío.");
        }
        if (titulo == null || titulo.trim().isEmpty()) {
            throw new IllegalArgumentException("El título de la tarea no puede estar vacío.");
        }
        if (horas <= 0) {
            throw new IllegalArgumentException("Las horas deben ser mayores que cero: " + horas);
        }
        this.codigo = codigo.trim();
        this.titulo = titulo.trim();
        this.horas = horas;
    }

    public String getCodigo() {
        return codigo;
    }

    public String getTitulo() {
        return titulo;
    }

    public double getHoras() {
        return horas;
    }

    public String mostrarInformacion() {
        return codigo + " - " + titulo + " (" + horas + " h)";
    }
}
