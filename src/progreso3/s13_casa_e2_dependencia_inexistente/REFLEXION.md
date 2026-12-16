# Reflexión — Progreso 3 / Semana 13 (SW-E2: Dependencia Inexistente)

1. **¿Por qué conviene una excepción específica?**
   Porque `ModuloNoEncontradoException` (y `DependenciaPropiaException` en el desafío) permite que `Main` capture cada tipo de falla de negocio de forma diferenciada, sin confundirlas con errores genéricos del lenguaje.

2. **¿Qué método debe declarar `throws`?**
   `obtenerModulo(String nombre)` declara `throws ModuloNoEncontradoException` porque puede no hallar el módulo, y `agregarDependencia(String nombreOrigen, String nombreDestino)` declara `throws ModuloNoEncontradoException, DependenciaPropiaException` al invocarlo y validar autodependencias.
