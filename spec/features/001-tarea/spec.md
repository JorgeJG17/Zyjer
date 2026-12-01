# 001 · Normalizacion de nomenclatura

**Estado:** implementada, pendiente de validacion manual

## Que hace

Aplica PascalCase a las clases y lower camelCase a los metodos, campos, parametros y variables propios del proyecto. Las constantes mantienen UPPER_SNAKE_CASE.

## Por que

El proyecto no aplicaba de forma consistente las convenciones de nomenclatura Java, lo que dificultaba su lectura y mantenimiento.

## Criterios de aceptacion

- Las 14 clases identificadas se renombran junto con sus archivos y todas sus referencias.
- El proyecto conserva exactamente 26 archivos Java de produccion y no queda ninguna clase eliminada sin sustituta.
- Los metodos, campos, parametros y variables propios usan lower camelCase; las clases usan PascalCase y las constantes UPPER_SNAKE_CASE.
- El manifest, los intents, los imports, los `tools:context` y los callbacks `android:onClick` resuelven simbolos existentes.
- `Modelo` y `ConexionSQLite` solo cambian identificadores Java; las cadenas SQL, tablas, columnas y `DB_VERSION` permanecen identicas.
- `assembleDebug` y `testDebugUnitTest` finalizan correctamente.
- La navegacion principal y los flujos de rutinas, ejercicios, historial, pesaje, calendario y notificaciones se validan manualmente antes de mover la feature a Hecho.

## Fuera de alcance

- Cambios de comportamiento, navegacion o diseno visual.
- Cambios en paquetes, IDs o nombres de recursos Android, layouts, drawables, extras y preferencias.
- Cambios del esquema SQLite, migraciones, consultas o valores persistentes.
- Correccion de erratas funcionales o ampliacion semantica de abreviaturas existentes.
