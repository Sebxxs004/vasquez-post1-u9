# CartViewModel TDD (Unidad 9)

Este repositorio contiene la implementación de `CartViewModel` siguiendo el ciclo Test-Driven Development (TDD) en Android, como se especifica en la actividad de Post-Contenido 1.

## Fases del Ciclo TDD Aplicadas

1. **RED (Rojo)**: Se crearon las interfaces `CartRepository`, los modelos `CartItem` y los estados `CartUiState`. Luego, se escribió `CartViewModelTest.kt` cubriendo los escenarios de éxito, error de red y estado de carga inicial. Como `CartViewModel` no existía, el código de test fallaba al compilar/ejecutar.
2. **GREEN (Verde)**: Se implementó `CartViewModel` con el código mínimo para hacer que los tests pasaran. Se manejó la obtención de datos y la suma total directamente en la función `loadCart`.
3. **REFACTOR (Refactorización)**: Con los tests en verde, se mejoró el código extrayendo la lógica del cálculo del total a una función pura (`calculateTotal`) y el manejo de excepciones a `errorMessage`, manteniendo todos los tests pasando. Se agregó también un test adicional para probar la función pura.

## Tests Unitarios

Los siguientes tests están incluidos y todos pasan (Barra Verde):
- `loadCart emits Success state with items and total`: Verifica el camino feliz.
- `loadCart emits Error when repository throws`: Verifica el manejo de errores (e.g. `IOException`).
- `loadCart emits Loading before Success`: Verifica la secuencia de emisión de estados usando Turbine.
- `calculateTotal returns 0 for empty list`: Verifica la función pura agregada en el refactor.

### Ejecución de Tests

Para ejecutar los tests, utiliza el siguiente comando:
```bash
./gradlew testDebugUnitTest
```
Al ejecutar, verás la salida indicando que todos los tests se completaron exitosamente.

*(Nota: Para completar la entrega, recuerda subir este proyecto a un repositorio de GitHub público con los 3 commits requeridos y añadir las capturas de pantalla de la barra verde en Android Studio.)*
