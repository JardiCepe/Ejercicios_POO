# Reflexión — Progreso 1 / Semana 3 (SW2.2: `Proyecto`)

1. **¿Qué representa la clase `Proyecto`, qué representan sus objetos y qué problema resuelve?**
   Representa un proyecto de software con `nombre`, `progreso`, `responsable` y `terminado`. Sus objetos representan proyectos reales en desarrollo y resuelven el control seguro del porcentaje de avance.

2. **¿Por qué `progreso` se valida entre 0 y 100 dentro de la clase?**
   Porque un porcentaje de avance fuera de ese rango no tiene sentido en el dominio; centralizar esa regla en `setProgreso(...)` asegura que ningún objeto quede con un valor inconsistente.

3. **¿Cómo garantiza `avanzar(int porcentaje)` que el estado siga siendo válido?**
   Solo suma incrementos positivos, limita el valor máximo a `100` y actualiza automáticamente `terminado = true` cuando el proyecto alcanza el `100%`.
