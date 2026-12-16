# Reflexión — Progreso 3 / Semana 12 (SW-P1: Empleados de Desarrollo)

1. **¿Qué comportamiento se resuelve dinámicamente?**
   El cálculo del bono (`calcularBono()`) y la presentación de información (`mostrarInformacion()`): al recorrer `ArrayList<Empleado>` en `EmpresaSoftware`, la JVM decide en tiempo de ejecución qué versión ejecutar según si el objeto es `Programador`, `Tester`, `Analista` o `ArquitectoSoftware`.

2. **¿Por qué `calcularPagoTotal()` puede reutilizar `calcularBono()`?**
   Porque `calcularPagoTotal()` es un método concreto en `Empleado` que suma `salarioBase + calcularBono()`. Aunque `calcularBono()` sea abstracto en `Empleado`, en tiempo de ejecución se resuelve automáticamente al método sobrescrito de la subclase correspondiente.
