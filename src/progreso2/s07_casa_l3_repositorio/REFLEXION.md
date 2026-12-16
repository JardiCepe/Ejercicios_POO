# Reflexión — Progreso 2 / Semana 7 (SW-L3: Repositorio y Commits)

1. **¿Quién controla el ciclo de vida de `Commit`?**
   La clase `Repositorio`, ya que instancia cada `Commit` dentro de `registrarCommit(...)` y administra su almacenamiento y eliminación en su `ArrayList<Commit>`.

2. **¿Por qué es composición?**
   Porque un `Commit` no se crea de forma aislada en `Main` ni tiene sentido fuera del `Repositorio` que registra su historial.

3. **¿Qué método de `ArrayList` ayuda a obtener el último índice?**
   `size()` (en concreto `commits.size() - 1`), que permite acceder o eliminar el último elemento con `commits.remove(commits.size() - 1)` en `eliminarUltimoCommit()`.
