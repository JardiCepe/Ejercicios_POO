# Reflexión — Progreso 2 / Semana 8 (Guiado: Herencia - `SistemaUsuarios`)

1. **¿Por qué `ArrayList<Usuario>` acepta objetos `Administrador`?**
   Porque `Administrador` extiende de `Usuario` (*es un* `Usuario`), por lo que cualquier instancia de una subclase es compatible con una colección tipada con la clase padre.

2. **¿Qué método se ejecuta al llamar `mostrarInformacion()`?**
   En tiempo de ejecución Java invoca la versión sobrescrita (`@Override`) correspondiente al tipo real de cada objeto (`Administrador`, `Desarrollador`, `Cliente` o `Soporte`).

3. **¿Qué diferencia hay entre el tipo de la variable y el tipo real del objeto?**
   El tipo de la variable (`Usuario`) define qué métodos conoce el compilador, mientras que el tipo real del objeto (`new Administrador(...)`) determina qué implementación sobrescrita se ejecuta al correr el programa.

4. **¿Por qué `SistemaUsuarios` representa agregación?**
   Porque los usuarios se crean en `Main` antes de pasarlos a `agregarUsuario(Usuario)`; su existencia no depende del sistema contenedor.

5. **¿Qué datos deberían permanecer en `Usuario` y cuáles en las hijas?**
   En `Usuario` permanecen los atributos comunes (`username`, `correo`), mientras que en cada subclase van únicamente los atributos propios de su rol (como `nivelAcceso`, `lenguajePrincipal`, `empresa` o `turno`).
