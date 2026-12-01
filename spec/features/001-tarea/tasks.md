# 001 · Normalizacion de nomenclatura — Tareas

## Inventario y seguridad

- [x] Registrar el estado inicial, los 26 archivos Java y sus hashes SHA-256.
- [x] Renombrar cada clase mediante un nombre temporal y verificar el recuento despues de cada movimiento.
- [x] Confirmar que cada archivo contiene la clase publica correspondiente.

## Implementacion

- [x] Renombrar las 14 clases y actualizar manifest, imports, intents y `tools:context`.
- [x] Normalizar metodos, campos, parametros y variables propios a lower camelCase.
- [x] Mantener las constantes en UPPER_SNAKE_CASE.
- [x] Actualizar los callbacks `android:onClick` y sus metodos Java.
- [x] Limitar `Modelo` y `ConexionSQLite` a identificadores Java.
- [x] Corregir el package esperado por el test instrumentado.

## Validacion y cierre

- [x] Confirmar 26 archivos Java y ausencia de referencias a los nombres antiguos.
- [x] Confirmar que las cadenas SQL y `DB_VERSION` no han cambiado.
- [x] Ejecutar `assembleDebug` y `testDebugUnitTest`.
- [ ] Ejecutar pruebas instrumentadas si se autoriza ADB y hay dispositivo o emulador.
- [ ] Completar la comprobacion manual de los flujos principales.
- [x] Guardar el inventario y los resultados en `output/documentacion.md`.
- [ ] Mover la feature a Hecho en `../../constitution/roadmap.md` despues de la validacion manual.

## Mantenimiento (checklist recurrente)
