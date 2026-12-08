package progreso3.s13_casa_e3_configuracion_invalida;

public class Main {
    public static void main(String[] args) {
        Desplegador desplegador = new Desplegador();

        System.out.println("--- SW-E3: CONFIGURACIÓN INVÁLIDA ---");
        // 1. Configuración compatible -> texto de éxito
        try {
            Configuracion prodOk = new Configuracion("PRODUCCION", 21, 4096);
            System.out.println(desplegador.desplegar(prodOk));
        } catch (ConfiguracionIncompatibleException | RecursosInsuficientesException e) {
            System.out.println("Error de despliegue: " + e.getMessage());
        }

        // 2. Versión incompatible -> ConfiguracionIncompatibleException
        try {
            Configuracion prodJavaViejo = new Configuracion("PRODUCCION", 8, 4096);
            System.out.println(desplegador.desplegar(prodJavaViejo));
        } catch (ConfiguracionIncompatibleException e) {
            System.out.println("Incompatible capturada: " + e.getMessage());
        } catch (RecursosInsuficientesException e) {
            System.out.println("Recursos capturados: " + e.getMessage());
        }

        // 3. Desafío: recursos insuficientes -> RecursosInsuficientesException
        try {
            Configuracion prodPocaRam = new Configuracion("PRODUCCION", 17, 512);
            System.out.println(desplegador.desplegar(prodPocaRam));
        } catch (ConfiguracionIncompatibleException e) {
            System.out.println("Incompatible capturada: " + e.getMessage());
        } catch (RecursosInsuficientesException e) {
            System.out.println("Desafío recursos insuficientes capturada: " + e.getMessage());
        }

        // 4. Memoria -1 -> IllegalArgumentException en construcción
        try {
            Configuracion invalida = new Configuracion("DESARROLLO", 17, -1);
            System.out.println(desplegador.desplegar(invalida));
        } catch (IllegalArgumentException e) {
            System.out.println("Error de construcción capturado: " + e.getMessage());
        } catch (ConfiguracionIncompatibleException | RecursosInsuficientesException e) {
            System.out.println("Error de despliegue: " + e.getMessage());
        } finally {
            System.out.println("Validación de configuraciones finalizada.");
        }
    }
}
