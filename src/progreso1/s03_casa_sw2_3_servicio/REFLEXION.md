# Reflexión — Progreso 1 / Semana 3 (SW2.3: `Servicio`)

1. **¿Qué representa la clase `Servicio`, qué representan sus objetos y qué problema resuelve?**
   Representa un servicio o microservicio de software con `nombre`, `puerto`, `activo` y `cantidadPeticiones`. Sus objetos modelan servicios desplegados y permiten controlar su ciclo de vida y conteo de tráfico.

2. **¿Por qué se validan `nombre`, `puerto` y `cantidadPeticiones` dentro de la clase?**
   Para evitar estados incoherentes como servicios sin nombre, puertos menores o iguales a cero o conteos negativos de peticiones, protegiendo los datos con encapsulamiento.

3. **¿Por qué `registrarPeticion()` depende de que el servicio esté activo?**
   Porque un servicio detenido no puede atender solicitudes; verificar `this.activo` dentro del método asegura que solo se contabilicen peticiones reales cuando el servicio está en ejecución.
