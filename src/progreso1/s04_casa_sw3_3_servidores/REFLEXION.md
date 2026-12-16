# Reflexión — Progreso 1 / Semana 4 (SW3.3: `Servidor`)

1. **¿Qué representa la clase `Servidor`, qué representan sus objetos y qué problema resuelve?**
   Modela servidores de infraestructura con `id`, `nombre`, `direccionIP` y `activo`. Sus objetos representan servidores individuales y resuelven tanto el registro total como el monitoreo global de cuántos están activos al mismo tiempo.

2. **¿Por qué el constructor incrementa `totalServidores` pero no `servidoresActivos`?**
   Porque al crearse un `Servidor` comienza apagado (`activo = false`). Sumar a `servidoresActivos` en el constructor distorsionaría el conteo real de máquinas encendidas.

3. **¿Por qué `activar()` y `desactivar()` verifican el estado previo antes de modificar `servidoresActivos`?**
   Para evitar contar dos veces un servidor que ya estaba encendido (`if (!this.activo)`) o restar de más si ya estaba apagado (`if (this.activo)`), manteniendo el contador estático consistente.
