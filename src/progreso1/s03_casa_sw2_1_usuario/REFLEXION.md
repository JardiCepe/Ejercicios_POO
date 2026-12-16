# Reflexión — Progreso 1 / Semana 3 (SW2.1: `Usuario`)

1. **¿Qué representa la clase `Usuario`, qué representan sus objetos y qué problema resuelve?**
   Representa una cuenta de usuario del sistema con `username`, `correo`, `nivel` y `activo`. Cada objeto modela un usuario real registrado, permitiendo controlar sus datos y estado de activación de forma encapsulada.

2. **¿Por qué se protegen los atributos con `private` y se validan en los setters?**
   Para impedir que se asignen valores inválidos desde fuera de la clase, como un `username` o `correo` vacío o un `nivel` negativo, manteniendo la integridad del objeto.

3. **¿Qué ventaja tiene usar `activar()` y `desactivar()` frente a cambiar `activo` directamente?**
   Hace más legible el código cliente y encapsula el cambio de estado detrás de operaciones concretas del dominio, sin exponer innecesariamente la representación interna.
