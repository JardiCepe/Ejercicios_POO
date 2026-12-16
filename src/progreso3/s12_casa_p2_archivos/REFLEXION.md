# Reflexión — Progreso 3 / Semana 12 (SW-P2: Procesamiento de Archivos)

1. **¿Qué datos son comunes?**
   `nombre` y `tamanoMB`, ya que cualquier archivo almacenado en `RepositorioArchivos` comparte esos atributos básicos y el método `mostrarInformacion()`.

2. **¿Qué datos justifican las subclases?**
   Cada formato tiene metadatos y reglas de compresión o procesamiento distintas: `codificacion` (40%) en `ArchivoTexto`, `resolucion` (75%) en `ArchivoImagen` y `duracionSegundos` (60%) en `ArchivoVideo`.
