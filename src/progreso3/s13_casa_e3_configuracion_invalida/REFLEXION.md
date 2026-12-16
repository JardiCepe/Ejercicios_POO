# Reflexión — Progreso 3 / Semana 13 (SW-E3: Configuración Inválida)

1. **¿Qué errores son de construcción y cuáles dependen de una operación?**
   Un error de construcción ocurre cuando un objeto nace con datos intrínsecamente inválidos (por ejemplo, `memoriaMB <= 0`, `versionJava <= 0` o `entorno` vacío en `Configuracion`, rechazados con `IllegalArgumentException`). Un error dependiente de una operación ocurre al evaluar una acción con reglas de contexto, como cuando `Desplegador.desplegar(...)` rechaza una configuración válida en sí misma por incompatibilidad con el entorno (`ConfiguracionIncompatibleException` o `RecursosInsuficientesException`).

2. **¿Dónde se usa `catch`?**
   En `Main`, que es la capa responsable de intentar las operaciones dentro de bloques `try`, capturar cada excepción específica para informar al usuario y asegurar el cierre o resumen en `finally`.
