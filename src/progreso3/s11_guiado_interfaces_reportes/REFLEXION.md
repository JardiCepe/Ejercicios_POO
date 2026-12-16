# Reflexión — Progreso 3 / Semana 11 (Guiado: Interfaces - Exportación y Validación de Reportes)

1. **¿Qué diferencia hay entre el contrato `Exportable` y una clase abstracta?**
   `Exportable` define únicamente una capacidad (`exportar()`) sin estado propio ni constructores, y puede ser implementada por clases que no comparten herencia; una clase abstracta sí puede tener atributos de instancia, constructores y métodos concretos, pero solo permite herencia simple.

2. **¿Por qué una clase puede implementar dos interfaces?**
   Porque implementar una interfaz significa asumir capacidades o contratos independientes (`implements Exportable, Validable`), y en Java no hay ambigüedad de herencia de estado cuando una clase como `ReporteCSV` cumple ambos contratos.

3. **¿Qué miembros de instancia puede tener una interfaz en este nivel del curso?**
   Ninguno: en este nivel las interfaces declaran únicamente las firmas abstractas de los métodos del contrato (sin atributos de instancia ni constructores).

4. **¿Por qué `GestorExportaciones` queda desacoplado?**
   Porque trabaja exclusivamente con `ArrayList<Exportable>` e invoca `e.exportar()` sin importar ni mencionar `ReportePDF`, `ReporteCSV`, `ReporteJSON` o `ReporteXML`.
