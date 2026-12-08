package progreso1.s03_casa_sw2_2_proyecto;

public class Main {
    public static void main(String[] args) {
        Proyecto p1 = new Proyecto();
        p1.setNombre("Sistema de Facturación");
        p1.setResponsable("Ana Torres");
        p1.setProgreso(40);

        Proyecto p2 = new Proyecto();
        p2.setNombre("Portal Académico");
        p2.setResponsable("Luis Vega");
        p2.setProgreso(150); // inválido: fuera de rango 0-100

        System.out.println("--- PRÁCTICA SW2.2: PROYECTO DE SOFTWARE ---");
        System.out.println(p1.mostrarInformacion());
        System.out.println(p2.mostrarInformacion());

        p1.avanzar(35);
        p1.avanzar(40); // no debe superar 100
        p2.avanzar(60);

        System.out.println("\n--- DESPUÉS DE AVANZAR PROGRESO ---");
        System.out.println(p1.mostrarInformacion());
        System.out.println(p2.mostrarInformacion());
    }
}
