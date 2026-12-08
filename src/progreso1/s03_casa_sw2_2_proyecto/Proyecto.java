package progreso1.s03_casa_sw2_2_proyecto;

public class Proyecto {
    private String nombre;
    private int progreso;
    private String responsable;
    private boolean terminado;

    public String getNombre() {
        return this.nombre;
    }

    public void setNombre(String nombre) {
        if (nombre != null && !nombre.trim().isEmpty()) {
            this.nombre = nombre.trim();
        }
    }

    public int getProgreso() {
        return this.progreso;
    }

    public void setProgreso(int progreso) {
        if (progreso >= 0 && progreso <= 100) {
            this.progreso = progreso;
            this.terminado = (this.progreso == 100);
        }
    }

    public String getResponsable() {
        return this.responsable;
    }

    public void setResponsable(String responsable) {
        if (responsable != null && !responsable.trim().isEmpty()) {
            this.responsable = responsable.trim();
        }
    }

    public boolean isTerminado() {
        return this.terminado;
    }

    public void setTerminado(boolean terminado) {
        this.terminado = terminado;
    }

    public void avanzar(int porcentaje) {
        if (porcentaje > 0) {
            int nuevoProgreso = this.progreso + porcentaje;
            if (nuevoProgreso >= 100) {
                this.progreso = 100;
                this.terminado = true;
            } else {
                this.progreso = nuevoProgreso;
            }
        }
    }

    public String mostrarInformacion() {
        return "Proyecto: " + this.nombre
                + " | Responsable: " + this.responsable
                + " | Progreso: " + this.progreso + "%"
                + " | Terminado: " + this.terminado;
    }
}
