# Reflexión — Progreso 2 / Semana 7 (Guiado: `ArrayList` - `Proyecto` y `Desarrollador`)

1. **¿Por qué la relación es agregación?**
   Porque `Proyecto` almacena un `ArrayList<Desarrollador>` con objetos creados fuera del proyecto (en `Main`), de modo que los desarrolladores tienen existencia propia e independiente.

2. **¿Qué pasa con `d1` si se elimina del proyecto?**
   Al llamar `eliminarDesarrollador(...)`, únicamente se quita su referencia de la lista de `Proyecto`; el objeto `d1` sigue existiendo en memoria y puede consultarse o agregarse a otro proyecto.

3. **¿Qué diferencia habría si `Proyecto` creara los desarrolladores?**
   La relación dejaría de ser agregación y pasaría a ser composición, ya que los objetos `Desarrollador` dependerían del ciclo de vida de `Proyecto`.

4. **¿Qué ventaja ofrece `ArrayList` frente a un arreglo fijo?**
   Permite crecer y reducirse dinámicamente al agregar o eliminar desarrolladores sin definir un tamaño máximo fijo ni dejar posiciones `null` intermedias.

5. **¿Qué retorna buscar si no existe?**
   `buscarDesarrollador(...)` retorna `null` cuando ningún integrante de la lista coincide con la identificación buscada.
