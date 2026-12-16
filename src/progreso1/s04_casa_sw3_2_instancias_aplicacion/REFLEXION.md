# Reflexión — Progreso 1 / Semana 4 (SW3.2: `Aplicacion` - Instancias de Aplicación)

1. **¿Qué representa la clase `Aplicacion`, qué representan sus objetos y qué problema resuelve?**
   Representa una aplicación desplegable con `id`, `nombre`, `version` y `ejecutando`. Sus objetos representan instancias concretas en el entorno y permiten controlar su encendido/apagado y cuántas aplicaciones existen registradas.

2. **¿Qué diferencia existe entre los atributos de instancia (`id`, `nombre`, `version`, `ejecutando`) y `totalAplicaciones`?**
   Los atributos de instancia describen a cada aplicación por separado, mientras que `totalAplicaciones` es un atributo `static` compartido por toda la clase para llevar el conteo global y generar los identificadores.

3. **¿Por qué `getTotalAplicaciones()` es `static`?**
   Porque consulta una propiedad de la clase (`totalAplicaciones`) y no de una aplicación en particular, permitiendo consultarlo mediante `Aplicacion.getTotalAplicaciones()`.
