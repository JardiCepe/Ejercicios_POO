# Reflexión — Progreso 1 / Semana 2 (SW1.3: `Tarea`)

1. **¿Qué representa la clase `Tarea`, qué representan sus objetos y qué problema resuelve?**
   La clase `Tarea` modela una actividad de desarrollo con `titulo`, `responsable`, `horasEstimadas` y `completada`. Cada objeto representa una tarea específica asignada a un integrante del equipo, facilitando consultar responsables, horas y estado de avance por separado.

2. **¿Por qué completar una sola tarea mantiene intacto el estado de las otras?**
   Cada instancia posee su propio valor de `completada`, por lo que ejecutar `completar()` en una tarea únicamente cambia esa referencia en memoria sin alterar las demás.

3. **¿Qué diferencia hay entre los miembros `public` y los de acceso por defecto?**
   Un miembro `public` es visible en todo el proyecto, mientras que un miembro sin modificador explícito (acceso por defecto) restringe su visibilidad únicamente a las clases del mismo paquete.
