# Reflexión — Progreso 1 / Semana 3 (Guiado Ej. 3: Constructores y `static` en `Dispositivo`)

1. **¿Para qué sirve un constructor?**
   Para inicializar los atributos de un objeto recién creado y dejarlo en un estado válido y coherente desde el instante en que se instancia con `new`.

2. **¿Cuándo se ejecuta?**
   Se ejecuta automáticamente una sola vez cada vez que se crea una nueva instancia usando el operador `new`, por ejemplo `new Dispositivo("Router", "Red")`.

3. **¿Por qué tiene el mismo nombre que la clase?**
   Es una regla sintáctica de Java para que el compilador identifique que ese bloque especial corresponde a la inicialización de objetos de esa clase y no a un método común.

4. **¿Un constructor utiliza tipo de retorno?**
   No. Ni siquiera lleva `void`; si se le colocara un tipo de retorno, Java lo trataría como un método normal y no como un constructor.

5. **¿Por qué utilizamos `this`?**
   Para diferenciar los atributos de la instancia (`this.nombre`, `this.tipo`) de los parámetros del constructor que se llaman igual.

6. **¿Qué ventaja tiene inicializar un objeto mediante constructor?**
   Evita crear objetos incompletos o con atributos en `null` por olvido, ya que obliga a entregar los datos esenciales al momento de instanciar y permite asignar valores iniciales automáticos como `activo = false` e `id`.

7. **¿Qué significa `static`?**
   Indica que un atributo o método pertenece a la clase en general y no a cada objeto individual, por lo que existe una única copia compartida por todas las instancias.

8. **¿Qué diferencia existe entre un atributo normal y uno `static`?**
   Un atributo normal (de instancia, como `nombre` o `id`) tiene un valor distinto en cada objeto; un atributo `static` (como `contador`) es compartido por toda la clase.

9. **Si existen diez objetos, ¿cuántos nombres podrían existir?**
   Hasta diez nombres diferentes, uno por cada instancia creada.

10. **Si existen diez objetos, ¿cuántas copias del contador `static` existen?**
    Una sola copia compartida en memoria para toda la clase `Dispositivo`.

11. **¿Por qué podemos llamar `getTotalCreados()` utilizando el nombre de la clase?**
    Porque el método está declarado como `static`, lo que lo vincula a la clase `Dispositivo` y no requiere haber creado una instancia para invocarlo (`Dispositivo.getTotalCreados()`).
