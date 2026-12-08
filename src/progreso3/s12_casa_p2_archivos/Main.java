package progreso3.s12_casa_p2_archivos;

public class Main {
    public static void main(String[] args) {
        Archivo a1 = new ArchivoTexto("readme.txt", 10.0, "UTF-8");
        Archivo a2 = new ArchivoTexto("manual_usuario.txt", 25.0, "ASCII");
        Archivo a3 = new ArchivoImagen("logo.png", 12.0, "1920x1080");
        Archivo a4 = new ArchivoImagen("banner_4k.png", 40.0, "3840x2160");
        Archivo a5 = new ArchivoVideo("demo_sistema.mp4", 200.0, 180);

        RepositorioArchivos repo = new RepositorioArchivos("Assets Proyecto POO");
        repo.agregarArchivo(a1);
        repo.agregarArchivo(a2);
        repo.agregarArchivo(a3);
        repo.agregarArchivo(a4);
        repo.agregarArchivo(a5);

        System.out.println("--- REPORTE DE PROCESAMIENTO DE ARCHIVOS ---");
        System.out.println(repo.generarReporte());

        System.out.println("\n--- TOTAL PROCESADO ---");
        System.out.println("Total procesado: " + repo.calcularTotalProcesado() + " MB");

        System.out.println("\n--- DESAFÍO: ARCHIVO CON MAYOR ESPACIO PROCESADO ---");
        Archivo mayor = repo.obtenerArchivoMayorEspacioProcesado();
        if (mayor != null) {
            System.out.println(mayor.mostrarInformacion());
        }
    }
}
