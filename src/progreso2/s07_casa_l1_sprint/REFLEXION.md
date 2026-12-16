# Reflexión — Progreso 2 / Semana 7 (SW-L1: Sprint y Tareas)

1. **¿Por qué no se pasan objetos `Tarea` a `crearTarea()`?**
   Porque la clase `Sprint` es la encargada de instanciar cada `Tarea` internamente a partir de `codigo`, `titulo` y `horas`, impidiendo que existan tareas sueltas creadas fuera del sprint.

2. **¿Qué relación se modela?**
   Se modela una relación de **composición** (`Sprint ◆— Tarea`), ya que el ciclo de vida de las tareas está ligado al del `Sprint` que las crea y contiene en su `ArrayList<Tarea>`.

3. **¿Qué sucede al eliminar una tarea?**
   Al retirar la tarea de la lista interna del `Sprint`, no queda ninguna referencia externa hacia ella en `Main`, por lo que deja de existir dentro del sistema (a diferencia de la agregación).
