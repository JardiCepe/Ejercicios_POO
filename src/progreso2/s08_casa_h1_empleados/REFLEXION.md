# Reflexión — Progreso 2 / Semana 8 (SW-H1: Empleados de Software)

1. **¿Qué va en la clase padre?**
   Los atributos comunes a todo empleado (`identificacion`, `nombre`, `salarioBase`) y los métodos base (`calcularBono()`, `mostrarInformacion()` y sus getters) para no repetirlos en cada subclase.

2. **¿Qué hace `super(...)`?**
   Invoca el constructor de la clase padre `Empleado` desde el constructor de cada hija (`Programador`, `Tester`, `Disenador`, `ArquitectoSoftware`) para inicializar los atributos heredados, o bien reutiliza un método del padre como `super.mostrarInformacion()`.

3. **¿Por qué la colección puede mezclar subtipos?**
   Porque `EmpresaSoftware` declara `ArrayList<Empleado>`, y por herencia todas las subclases son compatibles con el tipo `Empleado`, permitiendo almacenarlas y sumar sus bonos en un mismo recorrido.
