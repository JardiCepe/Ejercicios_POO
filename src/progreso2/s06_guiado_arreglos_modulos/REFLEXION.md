# Reflexión — Progreso 2 / Semana 6 (Guiado: Arreglos - `AnalizadorProyecto`)

1. **¿Por qué `Modulo[]` se declara como atributo del analizador?**
   Para que `AnalizadorProyecto` mantenga una relación estructural de asociación con el conjunto de módulos y sus métodos (`listarModulos()`, `contarTerminados()`, `calcularProgresoPromedio()`, `buscarModulo(...)`) puedan operar sobre ellos sin pedir el arreglo como parámetro cada vez.

2. **¿Qué representa cada posición del arreglo?**
   Cada posición almacena la referencia a un objeto `Modulo` del proyecto (o `null` si esa posición quedó vacía y no fue inicializada).

3. **¿Por qué un módulo puede existir sin el analizador?**
   Porque los objetos `Modulo` se instancian por fuera (en `Main`) y luego se pasan al constructor de `AnalizadorProyecto`. Si el analizador deja de existir, los módulos siguen existiendo de forma independiente.

4. **¿Qué relación existiría si solo se recibiera `Modulo[]` en un método?**
   Sería una relación de dependencia temporal (*usa a*), no una asociación estructural persistente entre objetos.

5. **¿Qué retorna `buscarModulo()` si no encuentra coincidencia?**
   Retorna `null`, lo que permite que `Main` verifique el resultado antes de intentar acceder a los métodos del módulo encontrado.
