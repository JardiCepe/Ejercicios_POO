# Reflexión — Progreso 3 / Semana 12 (Guiado: Polimorfismo - Sistema de Notificaciones)

1. **¿Por qué `Notificacion` no necesita saber cómo se envía un SMS?**
   Porque `Notificacion` solo define el contrato común (`public abstract String enviar()`) y los atributos compartidos (`destinatario`, `mensaje`); los detalles propios de cada canal pertenecen únicamente a cada subclase.

2. **¿Qué obliga a implementar el método abstracto?**
   La palabra clave `abstract` en el método `enviar()` de la clase padre `Notificacion` obliga por compilación a que toda subclase concreta provea su propia implementación con `@Override`.

3. **¿Por qué el `ArrayList` puede guardar objetos de tres clases distintas?**
   Porque `ArrayList<Notificacion>` acepta referencias del supertipo abstracto `Notificacion`, y `NotificacionEmail`, `NotificacionSMS` y `NotificacionPush` heredan directamente de ella.

4. **¿Qué ocurriría si una subclase concreta no implementa `enviar()`?**
   El código no compilaría: Java exige que la subclase implemente todos los métodos abstractos heredados o sea declarada también como `abstract`.
