# Reflexión — Progreso 3 / Semana 13 (Guiado: Excepciones - Sprint con Límite de Tareas)

1. **¿Por qué la lista no debe modificarse antes de validar?**
   Para garantizar atomicidad: si `agregarTarea(...)` validara después de hacer `tareas.add(tarea)`, una tarea que exceda `capacidadMaximaHoras` o tenga código duplicado dejaría corrupto el estado del `Sprint`.

2. **¿Qué diferencia hay entre una excepción de negocio y un error de programación?**
   Una excepción de negocio (checked, como `CapacidadSprintException` o `TareaDuplicadaException`) representa una regla del dominio que puede ocurrir en operación normal y debe manejarse; un error de programación o argumento inválido (`IllegalArgumentException` por horas `<= 0`) indica un uso incorrecto de la API o datos sin sentido.

3. **¿Qué obliga a hacer el compilador con `CapacidadSprintException`?**
   Como extiende de `Exception` (excepción verificada o *checked*), el compilador obliga a declararla con `throws CapacidadSprintException` en `agregarTarea(...)` y a capturarla con `try/catch` (o propagarla) donde se invoque, como en `Main`.
