# Reflexión — Progreso 2 / Semana 6 (SW-A2: Registro de Errores)

1. **¿Por qué `severidad` se compara con `equals()`?**
   Porque `severidad` es un `String` (objeto) y el operador `==` compara referencias de memoria, mientras que `equals()` (o `equalsIgnoreCase()`) compara el contenido real del texto.

2. **¿Qué diferencia existe entre contar y listar?**
   `contarPorSeveridad(...)` retorna un valor numérico (`int`) con la cantidad de coincidencias, mientras que `listarPorSeveridad(...)` construye y retorna un `String` con la información detallada de cada error encontrado.

3. **¿Qué hace el analizador con una posición `null`?**
   La omite mediante una comprobación `if (e != null)` en cada recorrido para evitar lanzar `NullPointerException` cuando el arreglo tiene espacios sin asignar.
