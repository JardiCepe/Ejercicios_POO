package progreso3.s13_casa_e3_configuracion_invalida;

public class Desplegador {
    public String desplegar(Configuracion config)
            throws ConfiguracionIncompatibleException, RecursosInsuficientesException {
        if (config == null) {
            throw new IllegalArgumentException("La configuración no puede ser null.");
        }

        String entorno = config.getEntorno();
        if ("PRODUCCION".equals(entorno)) {
            if (config.getVersionJava() < 17) {
                throw new ConfiguracionIncompatibleException(
                        "PRODUCCION requiere Java 17 o superior (actual: " + config.getVersionJava() + ")."
                );
            }
            if (config.getMemoriaMB() < 2048) {
                throw new RecursosInsuficientesException(
                        "PRODUCCION requiere al menos 2048 MB (actual: " + config.getMemoriaMB() + " MB)."
                );
            }
        } else if ("STAGING".equals(entorno)) {
            if (config.getVersionJava() < 11) {
                throw new ConfiguracionIncompatibleException(
                        "STAGING requiere Java 11 o superior (actual: " + config.getVersionJava() + ")."
                );
            }
            if (config.getMemoriaMB() < 1024) {
                throw new RecursosInsuficientesException(
                        "STAGING requiere al menos 1024 MB (actual: " + config.getMemoriaMB() + " MB)."
                );
            }
        } else if (!"DESARROLLO".equals(entorno)) {
            throw new ConfiguracionIncompatibleException("Entorno no reconocido: " + entorno);
        }

        return "Despliegue exitoso -> " + config.mostrarInformacion();
    }
}
