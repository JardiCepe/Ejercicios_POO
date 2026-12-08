package progreso1.s05_practica_appstore.modelo;

public class AppStore {
    private static final int MAX = 4;
    public static final double PORCENTAJE_POLITICA = 0.25;
    public static final int LIMITE_DEPORTE_AVENTURA = 10;
    public static final int LIMITE_ACCION_VELOCIDAD = 15;

    private Juego juegos[];
    private int indice;

    public AppStore() {
        juegos = new Juego[MAX];
        indice = -1;
    }

    public int getIndice() {
        return indice;
    }

    public void cargarDatos() {
        // invoca al metodo agregarJuego() como si fuera un void pq no voy a dar ningún mensaje al usuario
        agregarJuego(new Juego("Fifa2026", "Deportes", 45, 58, 15));
        agregarJuego(new Juego("Roblox", "Acción", 25, 90, 20));
    }

    public Juego[] getJuegos() {
        return juegos;
    }

    /*
        no es necesario el set porque el ingreso debería ser por cada elemento
        public void setJuegos(Juego juegos[]) {
            this.juegos = juegos;
        }
     */
    public boolean agregarJuego(Juego j) {
        if (j != null && indice < MAX - 1) {
            juegos[++indice] = j;
            return true;
        }
        return false;
    }

    public Juego buscarJuego(String nombre) {
        if (nombre != null && !nombre.trim().isEmpty()) {
            for (int i = 0; i <= indice; i++) {
                if (juegos[i].getNombre().equalsIgnoreCase(nombre)) {
                    return juegos[i];
                }
            }
            return null;
        }
        return null;
    }

    public boolean comprar(String nombre, int cantidad) {
        if (nombre != null && !nombre.trim().isEmpty() && cantidad > 0) {
            Juego j = buscarJuego(nombre);
            if (j != null) {
                return j.comprar(cantidad);
            }
        }
        return false;
    }

    public double vender(String nombre, int cantidad) {
        // no voy a validar los paràmetros pq el buscar ya lo valida y el vender
        // del producto tbn
        Juego j = buscarJuego(nombre);
        if (j != null) {
            if (j.vender(cantidad)) {
                return j.getPrecio() * cantidad;
            } else {
                return 0;
            }
        }
        return 0;
    }

    public String masVendido() {
        String nombre = "";
        int mayor;
        if (indice >= 0) {
            nombre = juegos[0].getNombre();
            mayor = juegos[0].getLicenciasVendidas();
            for (Juego j : juegos) {
                if (j != null) {
                    if (j.getLicenciasVendidas() > mayor) {
                        nombre = j.getNombre();
                        mayor = j.getLicenciasVendidas();
                    }
                } else {
                    return nombre;
                }
            }
        }
        return nombre;
    }

    public double calcularDescuentoVolumen(int cantRompecabezas, int cantDeportes, int cantAccion, double totalPedido) {
        if (totalPedido <= 0) {
            return 0.0;
        }
        if (cantRompecabezas >= 25) {
            return totalPedido * 0.20;
        }
        if (cantDeportes >= 20 && cantAccion >= 15) {
            return totalPedido * 0.15;
        }
        return 0.0;
    }

    public String consultarDescuentoVolumen(int cantRompecabezas, int cantDeportes, int cantAccion, double totalPedido) {
        double descuento = calcularDescuentoVolumen(cantRompecabezas, cantDeportes, cantAccion, totalPedido);
        if (cantRompecabezas >= 25) {
            return "Aplica promoción 1 (20%): descuento de $" + descuento + " | Total final: $" + (totalPedido - descuento);
        }
        if (cantDeportes >= 20 && cantAccion >= 15) {
            return "Aplica promoción 2 (15%): descuento de $" + descuento + " | Total final: $" + (totalPedido - descuento);
        }
        return "No aplica descuento por volumen. Total: $" + totalPedido;
    }

    public String darJuegoMenosVendido() {
        if (indice < 0) {
            return "NINGUNO";
        }
        int menor = juegos[0].getLicenciasVendidas();
        int mayor = juegos[0].getLicenciasVendidas();
        String nombreMenor = juegos[0].getNombre();

        for (int i = 1; i <= indice; i++) {
            int vendidas = juegos[i].getLicenciasVendidas();
            if (vendidas < menor) {
                menor = vendidas;
                nombreMenor = juegos[i].getNombre();
            }
            if (vendidas > mayor) {
                mayor = vendidas;
            }
        }
        if (menor == mayor) {
            return "NINGUNO";
        }
        return nombreMenor;
    }

    public String darComprasPorPorentaje() {
        String nombreMenosVendido = darJuegoMenosVendido();
        if ("NINGUNO".equals(nombreMenosVendido)) {
            return "NINGUNO";
        }
        Juego menosVendido = buscarJuego(nombreMenosVendido);
        if (menosVendido == null) {
            return "NINGUNO";
        }
        double umbral = menosVendido.getLicenciasDisponibles() * PORCENTAJE_POLITICA;
        StringBuilder resultado = new StringBuilder();
        for (int i = 0; i <= indice; i++) {
            if (juegos[i].getLicenciasDisponibles() < umbral) {
                if (resultado.length() > 0) {
                    resultado.append(", ");
                }
                resultado.append(juegos[i].getNombre());
            }
        }
        return resultado.length() == 0 ? "NINGUNO" : resultado.toString();
    }

    public String metodo1() {
        String juegosAComprar = darComprasPorPorentaje();
        if ("NINGUNO".equals(juegosAComprar)) {
            return "Según la política porcentaje, no es necesario comprar ningún juego.";
        }
        return "Según la política porcentaje, se deberían comprar los siguientes juegos: " + juegosAComprar;
    }

    public boolean seDebeComprarPorCategoria(String nombreJuego) {
        Juego j = buscarJuego(nombreJuego);
        if (j == null || j.getCategoria() == null) {
            return false;
        }
        String cat = j.getCategoria().trim().toLowerCase();
        int disponibles = j.getLicenciasDisponibles();
        if (cat.equals("deporte") || cat.equals("deportes") || cat.equals("aventura")) {
            return disponibles < LIMITE_DEPORTE_AVENTURA;
        }
        if (cat.equals("accion") || cat.equals("acción") || cat.equals("velocidad")) {
            return disponibles < LIMITE_ACCION_VELOCIDAD;
        }
        return false;
    }

    public String metodo2() {
        StringBuilder resultado = new StringBuilder();
        for (int i = 0; i <= indice; i++) {
            String nombre = juegos[i].getNombre();
            if (seDebeComprarPorCategoria(nombre)) {
                if (resultado.length() > 0) {
                    resultado.append(", ");
                }
                resultado.append(nombre);
            }
        }
        return resultado.length() == 0 ? "NINGUNO" : resultado.toString();
    }
}
