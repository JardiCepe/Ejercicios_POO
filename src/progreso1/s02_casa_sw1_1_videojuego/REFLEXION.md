# Reflexión — Progreso 1 / Semana 2 (SW1.1: `Videojuego`)

1. **¿Qué representa la clase `Videojuego`, qué representan sus objetos y qué problema resuelve?**
   La clase `Videojuego` representa el modelo general de un juego dentro de una plataforma (`nombre`, `genero`, `version`, `activo`). Cada objeto creado en `Main` representa un videojuego concreto con su propio estado, lo que permite gestionar varios juegos independientes sin duplicar variables sueltas.

2. **¿Cuáles atributos o métodos son `public` y cuáles tienen acceso por defecto, y qué diferencia hay?**
   En la guía original, `nombre`, `genero`, `mostrarInformacion()` e `iniciar()` se declaran `public` (accesibles desde cualquier paquete), mientras que `version`, `activo`, `cerrar()` y `mostrarVersion()` usan acceso por defecto (visibles solo dentro del mismo paquete). En la implementación final del paquete además se encapsularon los atributos con `private` y getters/setters para controlar el acceso.

3. **¿Qué ocurre con los otros videojuegos cuando se modifica uno?**
   No se ven afectados. Si se inicia o cierra un objeto `Videojuego`, o se cambia su versión, cada instancia mantiene sus propios atributos de forma independiente.
