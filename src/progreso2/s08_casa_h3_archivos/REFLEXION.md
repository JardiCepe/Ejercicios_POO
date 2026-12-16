# Reflexión — Progreso 2 / Semana 8 (SW-H3: Archivos de un Sistema)

1. **¿Qué datos son comunes?**
   `nombre` y `tamanoMB`, ya que todo archivo en el sistema tiene un nombre y ocupa un tamaño inicial sin importar su formato.

2. **¿Por qué no duplicarlos?**
   Para evitar código repetido en `ArchivoTexto`, `ArchivoImagen`, `ArchivoVideo` y `ArchivoAudio`, y facilitar el mantenimiento si cambia la forma de guardar o validar esos datos comunes.

3. **¿Qué método se ejecuta en un `for-each` de `Archivo`?**
   Al llamar `a.calcularEspacioProcesado()` o `a.mostrarInformacion()` dentro de `RepositorioArchivos`, se ejecuta dinámicamente la versión sobrescrita de la subclase real de cada objeto `Archivo`.
