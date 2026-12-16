# Reflexión — Progreso 2 / Semana 7 (SW-L2: Empresa y Proyectos)

1. **¿Por qué `Proyecto` no depende de `EmpresaSoftware`?**
   Porque los objetos `Proyecto` se crean de manera independiente en `Main` y no guardan ni necesitan ninguna referencia hacia `EmpresaSoftware` para existir.

2. **¿Qué evidencia la agregación?**
   El hecho de que `agregarProyecto(Proyecto)` reciba instancias ya creadas desde fuera y las guarde en `ArrayList<Proyecto>`, y que al usar `eliminarProyecto(...)` el objeto siga existiendo fuera de la empresa.

3. **¿Qué retornaría `buscarProyecto()`?**
   Retorna el objeto `Proyecto` cuyo nombre coincida con el parámetro buscado, o `null` si no se encuentra en la lista.
