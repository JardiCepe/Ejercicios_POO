# Reflexión — Progreso 3 / Semana 13 (SW-E1: Usuario Duplicado)

1. **¿Por qué esta regla pertenece a `RegistroUsuarios`?**
   Porque un objeto `Usuario` individual solo conoce sus propios datos (`username`, `correo`); quien administra la colección completa y puede detectar duplicados entre registros es `RegistroUsuarios`.

2. **¿Por qué la excepción comunica mejor el motivo?**
   A diferencia de retornar simplemente `false` o `null`, lanzar `UsuarioDuplicadoException` o `CorreoDuplicadoException` distingue exactamente qué regla falló y entrega un mensaje descriptivo mediante `getMessage()`.
