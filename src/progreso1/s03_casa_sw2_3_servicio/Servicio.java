package progreso1.s03_casa_sw2_3_servicio;

public class Servicio {
    private String nombre;
    private int puerto;
    private boolean activo;
    private int cantidadPeticiones;

    public String getNombre() {
        return this.nombre;
    }

    public void setNombre(String nombre) {
        if (nombre != null && !nombre.trim().isEmpty()) {
            this.nombre = nombre.trim();
        }
    }

    public int getPuerto() {
        return this.puerto;
    }

    public void setPuerto(int puerto) {
        if (puerto > 0) {
            this.puerto = puerto;
        }
    }

    public boolean isActivo() {
        return this.activo;
    }

    public void setActivo(boolean activo) {
        this.activo = activo;
    }

    public int getCantidadPeticiones() {
        return this.cantidadPeticiones;
    }

    public void setCantidadPeticiones(int cantidadPeticiones) {
        if (cantidadPeticiones >= 0) {
            this.cantidadPeticiones = cantidadPeticiones;
        }
    }

    public void iniciar() {
        this.activo = true;
    }

    public void detener() {
        this.activo = false;
    }

    public void registrarPeticion() {
        if (this.activo) {
            this.cantidadPeticiones++;
        }
    }

    public String mostrarEstado() {
        return "Servicio: " + this.nombre
                + " | Puerto: " + this.puerto
                + " | Activo: " + this.activo
                + " | Peticiones: " + this.cantidadPeticiones;
    }
}
