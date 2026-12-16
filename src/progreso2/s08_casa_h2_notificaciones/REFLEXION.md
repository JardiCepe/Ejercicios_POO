# Reflexión — Progreso 2 / Semana 8 (SW-H2: Tipos de Notificación)

1. **¿Por qué `generarMensaje()` pertenece a la jerarquía?**
   Porque todas las notificaciones comparten la operación de generar su mensaje de salida, permitiendo que la clase padre `Notificacion` defina el contrato y cada canal lo especialice mediante `@Override`.

2. **¿Qué ocurre si no se sobrescribe?**
   Si una subclase no sobrescribe `generarMensaje()`, heredará y ejecutará la implementación genérica definida en `Notificacion`, perdiendo el formato propio del canal.

3. **¿Qué ventaja ofrece el tipo padre?**
   Permite que `GestorNotificaciones` administre un único `ArrayList<Notificacion>` y llame `n.generarMensaje()` de forma uniforme sin conocer ni depender de cada subclase concreta.
