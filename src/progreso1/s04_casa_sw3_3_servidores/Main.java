package progreso1.s04_casa_sw3_3_servidores;

public class Main {
    public static void main(String[] args) {
        Servidor s1 = new Servidor("ServidorWeb", "192.168.1.20");
        Servidor s2 = new Servidor("ServidorBD", "192.168.1.30");
        Servidor s3 = new Servidor("ServidorCache", "192.168.1.40");

        System.out.println("--- PRÁCTICA SW3.3: SERVIDORES (INICIAL) ---");
        System.out.println("Total servidores: " + Servidor.getTotalServidores());
        System.out.println("Servidores activos: " + Servidor.getServidoresActivos());

        s1.activar();
        s1.activar(); // ya activo, no vuelve a incrementar
        s2.activar();
        s3.desactivar(); // ya apagado, no decrementa

        System.out.println("\n--- TRAS ACTIVAR S1 Y S2 ---");
        System.out.println(s1.mostrarEstado());
        System.out.println(s2.mostrarEstado());
        System.out.println(s3.mostrarEstado());
        System.out.println("Servidores activos: " + Servidor.getServidoresActivos());

        s2.desactivar();
        System.out.println("\n--- TRAS DESACTIVAR S2 ---");
        System.out.println("Servidores activos: " + Servidor.getServidoresActivos());
    }
}
