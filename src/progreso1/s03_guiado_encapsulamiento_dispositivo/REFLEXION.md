# Reflexión — Progreso 1 / Semana 3 (Guiado Ej. 2: Encapsulamiento en `Dispositivo`)

1. **¿Por qué utilizamos `private`?**
   Para ocultar los atributos internos de la clase (`nombre`, `tipo`, `activo`) y evitar que otras clases como `Main` los modifiquen directamente sin pasar por validaciones o reglas de la propia clase.

2. **¿Qué diferencia existe entre modificar directamente un atributo y utilizar un setter?**
   La asignación directa (`d.nombre = ""`) acepta cualquier valor sin control; en cambio, un setter (`setNombre(...)`) permite verificar antes de guardar (por ejemplo, rechazar cadenas vacías o nulas).

3. **¿Para qué sirve un getter?**
   Es un método público (`getNombre()`, `getTipo()`, `isActivo()`) que permite consultar de forma segura el valor de un atributo privado desde fuera de la clase.

4. **¿Para qué sirve un setter?**
   Es un método público que permite actualizar un atributo privado aplicando validaciones para proteger la consistencia del objeto.

5. **¿Qué representa `this`?**
   Es una referencia al propio objeto actual que está ejecutando el método, útil para distinguir sus atributos de los parámetros recibidos.

6. **¿Qué diferencia existe entre `this.nombre` y `nombre`?**
   `this.nombre` hace referencia al atributo de instancia del objeto, mientras que `nombre` (sin `this`) hace referencia al parámetro local que recibe el método o setter.

7. **¿Dónde podemos colocar validaciones?**
   Principalmente dentro de los setters, constructores y métodos de acción de la clase, antes de asignar o modificar los atributos privados.

8. **¿Qué ventaja tiene que la propia clase controle sus datos?**
   Garantiza que el objeto nunca quede en un estado inválido sin importar desde dónde se use, y centraliza las reglas en un solo lugar en vez de repetirlas en `Main`.

9. **¿Todos los atributos deben tener necesariamente un setter?**
   No. Atributos autogenerados o de solo lectura (como un `id` único o un estado que solo deba cambiar mediante acciones específicas) pueden tener únicamente getter o cambiarse solo mediante métodos de negocio.

10. **¿Es mejor modificar el atributo directamente o utilizar un método que represente la acción?**
    Es mejor usar métodos de acción como `activar()` y `desactivar()`, porque expresan claramente la intención del dominio y permiten incluir reglas o mensajes asociados al cambio de estado.
