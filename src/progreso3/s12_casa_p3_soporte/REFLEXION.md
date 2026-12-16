# Reflexión — Progreso 3 / Semana 12 (SW-P3: Tareas de Soporte)

1. **¿Por qué hay dos métodos abstractos?**
   Porque tanto el criterio de prioridad (`calcularPrioridad()`) como la estimación de tiempo (`estimarHoras()`) dependen completamente de si la tarea es `Incidente`, `SolicitudCambio` o `Consulta`, sin existir una fórmula única válida en `TareaSoporte`.

2. **¿Puede una clase abstracta tener un método concreto adicional?**
   Sí. Por ejemplo, `TareaSoporte` implementa el método concreto `mostrarInformacion()`, el cual reutiliza directamente los métodos abstractos `calcularPrioridad()` y `estimarHoras()` para construir el resumen base.
