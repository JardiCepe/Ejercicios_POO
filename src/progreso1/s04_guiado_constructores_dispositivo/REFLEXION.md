# Reflexión — Progreso 1 / Semana 4 (Guiado Ej. 3: Constructores y `static` en `Dispositivo`)

1. **¿Para qué sirve un constructor?**
   Sirve para inicializar los atributos de un objeto (`id`, `nombre`, `tipo`) en el momento exacto de su creación con `new`.

2. **¿Cuándo se ejecuta?**
   Se ejecuta automáticamente cada vez que se instancia un objeto de la clase `Dispositivo`.

3. **¿Por qué tiene el mismo nombre que la clase?**
   Porque Java exige que el constructor comparta el nombre exacto de la clase para distinguirlo de los métodos regulares.

4. **¿Un constructor utiliza tipo de retorno?**
   No, los constructores no declaran ningún tipo de retorno, ni siquiera `void`.

5. **¿Por qué utilizamos `this`?**
   Para referenciar los atributos propios de la instancia actual (`this.nombre`, `this.tipo`, `this.id`) y evitar ambigüedad con los parámetros del constructor.

6. **¿Qué ventaja tiene inicializar un objeto mediante constructor?**
   Garantiza que todo `Dispositivo` nazca con su `id` correlativo asignado y sus datos obligatorios completos desde la primera línea.

7. **¿Qué significa `static`?**
   Significa que el miembro pertenece a la clase y no a una instancia particular, existiendo en una única copia compartida.

8. **¿Qué diferencia existe entre un atributo normal y uno `static`?**
   Los atributos normales (`id`, `nombre`, `tipo`) guardan valores propios por cada objeto; el atributo `static` (`contador`) acumula el total compartido entre todos.

9. **Si existen diez objetos, ¿cuántos nombres podrían existir?**
   Hasta diez nombres distintos, uno en cada objeto `Dispositivo`.

10. **Si existen diez objetos, ¿cuántas copias del contador `static` existen?**
    Solo una copia de `contador` compartida por las diez instancias.

11. **¿Por qué podemos llamar `getTotalCreados()` utilizando el nombre de la clase?**
    Porque es un método `static`, por lo que puede invocarse directamente como `Dispositivo.getTotalCreados()` incluso antes de crear el primer objeto.
