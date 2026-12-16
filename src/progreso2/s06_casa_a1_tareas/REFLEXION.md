# Reflexión — Progreso 2 / Semana 6 (SW-A1: Tareas de Desarrollo)

1. **¿Quién crea las tareas?**
   Las instancias de `Tarea` se crean en `Main` fuera de `AnalizadorTareas`, y el arreglo `Tarea[]` se entrega posteriormente al constructor del analizador.

2. **¿Por qué es asociación?**
   Porque `AnalizadorTareas` conserva una referencia al arreglo `Tarea[]` como atributo para consultarlo en sus métodos, pero no controla el ciclo de vida ni la creación de las tareas.

3. **¿Qué retorna el máximo si no hay tareas?**
   `obtenerTareaMayorDuracion()` retorna `null` cuando el arreglo está vacío o solo contiene posiciones `null`, evitando errores y permitiendo que `Main` maneje el caso.
