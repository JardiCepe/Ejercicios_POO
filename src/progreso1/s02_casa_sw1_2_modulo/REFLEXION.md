# Reflexión — Progreso 1 / Semana 2 (SW1.2: `Modulo`)

1. **¿Qué representa la clase `Modulo`, qué representan sus objetos y qué problema resuelve?**
   La clase `Modulo` representa un componente funcional dentro de un sistema de software (`nombre`, `lenguaje`, `version`, `terminado`). Sus tres objetos (`Login`, `Inventario`, `Reportes`) representan módulos reales del proyecto, resolviendo el seguimiento individual del avance de cada parte del sistema.

2. **¿Por qué marcar un módulo como terminado no afecta a los demás?**
   Porque `terminado` es un atributo de instancia: cada objeto `Modulo` guarda su propia copia del booleano, así que llamar `marcarTerminado()` sobre `Login` solo cambia el estado de esa instancia.

3. **¿Qué diferencia hay entre los miembros `public` y los de acceso por defecto?**
   Los miembros `public` pueden invocarse desde cualquier paquete del proyecto, mientras que los de acceso por defecto (*package-private*, sin palabra reservada) únicamente son accesibles desde clases ubicadas en el mismo paquete.
