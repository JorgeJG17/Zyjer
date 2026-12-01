# 001 · Normalización de nomenclatura — Plan

## Resumen

Refactorizar toda la capa Java sin modificar el comportamiento, navegación, recursos Android ni el esquema SQLite. Se incluirán módulos activos y el paquete eventos/ aunque esté en desuso.

## Cambios principales

- Renombrar clases que no cumplen PascalCase, junto con sus archivos, constructores, imports, intents y declaraciones del AndroidManifest. Ejemplos: ventana_entrenar → VentanaEntrenar, ventanaAjuste → VentanaAjuste, dias_Eventos → DiasEventos.
- Mantener las siglas y erratas existentes en clases ya iniciadas en mayúscula (RutinasTL, ConexionSQLite, CaledarTL), según lo acordado.
- Renombrar campos, variables locales, parámetros y métodos propios a lower camelCase en todos los archivos Java.
- Actualizar todas las llamadas Java y los callbacks declarados mediante android:onClick en layouts XML.
- Aplicar el mismo criterio a Modelo y ConexionSQLite, limitado a sus identificadores Java: no se cambiarán consultas, tablas, columnas, versión ni migraciones de SQLite.
- Mantener sin cambios paquetes, nombres/IDs de recursos Android, nombres de layouts y drawables, textos, claves de extras e identificadores SQL.
- Generar spec/features/001-tarea/output/documentacion.md con el inventario de renombrados, archivos afectados y validaciones realizadas; al completar la feature, moverla a “Hecho” en el roadmap.

## Validación

- Compilar con Gradle y ejecutar los tests unitarios existentes.
- Ejecutar tests instrumentados si hay emulador o dispositivo disponible.
- Verificar que no quedan referencias a las clases o métodos renombrados y que el manifest y los callbacks XML apuntan a símbolos existentes.
- Hacer una comprobación manual de inicio, navegación principal, rutinas, ejercicios, historial, pesaje, calendario y notificaciones para confirmar que el refactor no altera el funcionamiento.
- Confirmar mediante revisión que el esquema SQLite y sus sentencias SQL permanecen idénticos.

## Protocolo contra borrados

- Registrar antes de modificar el proyecto la lista, tamano y SHA-256 de los 26 archivos Java.
- Renombrar una clase cada vez mediante un nombre temporal, comprobando antes y despues el nombre fisico exacto del archivo.
- Detener el proceso si el recuento deja de ser 26, queda un archivo temporal, el destino esta vacio o no coincide con su clase publica.
- Compilar despues de la fase de clases y despues de cada bloque de identificadores.
- No usar `reset`, `checkout` ni operaciones que puedan sobrescribir los cambios existentes.

## Suposiciones

- El alcance es exclusivamente Java y referencias necesarias desde XML/manifest.
- Se preservarán los cambios no confirmados ya presentes en el árbol de trabajo; no se revertirá ni sobrescribirá trabajo existente.
- La autorización recibida para Modelo y ConexionSQLite cubre únicamente refactor nominal, sin cambios de persistencia.
- Las constantes `static final` mantienen UPPER_SNAKE_CASE y las abreviaturas existentes no se expanden.

