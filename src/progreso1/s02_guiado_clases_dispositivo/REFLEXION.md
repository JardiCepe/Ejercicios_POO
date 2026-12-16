# Reflexión — Progreso 1 / Semana 2 (Guiado: Clases y Objetos - `Dispositivo`)

1. **¿Qué diferencia existe entre una clase y un objeto?**
   La clase (`Dispositivo`) es la plantilla o molde que define qué atributos y métodos tendrá un tipo de elemento. El objeto es una instancia concreta creada a partir de esa clase en memoria (por ejemplo, `d1` para la laptop o `d2` para el servidor), con valores propios.

2. **¿Qué representa un atributo?**
   Representa una característica o dato que describe el estado de un objeto en un momento dado, como `nombre`, `tipo` o `activo`.

3. **¿Qué representa un método?**
   Representa una acción o comportamiento que el objeto puede realizar sobre sus datos, como `activar()`, `mostrarEstado()` o `mostrarInformacion()`.

4. **¿Qué significa `public`?**
   Es un modificador de acceso que indica que la clase, atributo o método puede ser accedido desde cualquier otra clase del proyecto, incluso si está en otro paquete.

5. **¿Qué observaste cuando un atributo o método no tenía modificador?**
   Tiene acceso por defecto (*package-private*), lo que significa que solo puede utilizarse desde clases que pertenezcan al mismo paquete (`progreso1.s02_guiado_clases_dispositivo`), como `Main`, pero no desde otros paquetes.

6. **¿Cada objeto conserva sus propios valores?**
   Sí. Al modificar los atributos de `d1` (como activarlo con `d1.activar()`), los valores de `d2` permanecen independientes porque cada objeto ocupa su propio espacio en memoria.

7. **¿Puede un mismo método producir resultados diferentes según el objeto que lo ejecute?**
   Sí. Llamar `mostrarInformacion()` o `mostrarEstado()` en `d1` y en `d2` ejecuta la misma lógica, pero imprime resultados distintos porque cada instancia lee sus propios atributos.

8. **¿Qué elementos representan datos?**
   Los atributos (`nombre`, `tipo`, `activo`) y las variables locales o valores almacenados dentro de cada objeto.

9. **¿Qué elementos representan comportamiento?**
   Los métodos definidos en la clase (`mostrarInformacion()`, `mostrarEstado()`, `activar()`), que consultan o modifican el estado del objeto.
