# Reflexión — Progreso 2 / Semana 6 (SW-A3: Versiones de Software)

1. **¿Qué representa cada posición?**
   Cada posición del arreglo `VersionSoftware[]` representa una referencia a una versión publicada o registrada del sistema (o `null` si está libre).

2. **¿Qué debe retornar `buscarVersion()` si no existe?**
   Debe retornar `null` para indicar de forma clara que ninguna versión del arreglo coincide con el número buscado.

3. **¿Por qué el arreglo está en el constructor?**
   Para establecer la asociación desde que se crea `AnalizadorVersiones`, asegurando que todos sus métodos de consulta trabajen directamente sobre el arreglo almacenado como atributo.
