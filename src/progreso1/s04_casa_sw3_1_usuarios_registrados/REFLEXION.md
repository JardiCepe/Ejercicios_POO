# Reflexión — Progreso 1 / Semana 4 (SW3.1: `Usuario` - Usuarios Registrados)

1. **¿Qué representa la clase `Usuario`, qué representan sus objetos y qué problema resuelve?**
   Modela cuentas registradas con identificador correlativo único (`id`), `username`, `correo` y estado `activo`. Cada objeto representa un usuario concreto del sistema y resuelve la asignación automática de IDs y el conteo total de registros.

2. **¿Por qué `id` y `activo` no se piden como parámetros del constructor?**
   Porque son reglas internas de inicialización: `activo` siempre empieza en `true` al registrarse y el `id` debe generarse automáticamente a partir de `contadorUsuarios` para evitar IDs repetidos o manipulados manualmente.

3. **¿Por qué `contadorUsuarios` debe declararse `static`?**
   Porque si fuera un atributo de instancia cada usuario tendría su propio contador en `1`, mientras que al ser `static` todos comparten el mismo acumulador y cada nuevo `Usuario` recibe un `id` único consecutivo.
