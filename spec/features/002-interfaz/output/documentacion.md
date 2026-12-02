# Documentacion de la feature 002

## Resultado

Se adapto la interfaz activa de ZyJer para distribuir y desplazar el contenido segun el espacio disponible. Las fotografias de ejercicios se muestran completas en tarjetas y se pueden abrir en un visor a pantalla completa con pellizco, arrastre y doble toque. El responsable del proyecto acepto el resultado visual en su dispositivo el 02/12/2026.

La feature figura como implementada en `spec.md` y como Hecho en el roadmap. No se creo ningun commit.

## Archivos afectados

### Java

| Archivo | Cambio |
|---|---|
| `app/src/main/java/app/jjg/zyjer/ui/ExerciseImageLoader.java` | Clase nueva: comprueba la ruta y decodifica una copia de la imagen ajustada a la pantalla; devuelve `null` si falta o no se puede leer. |
| `app/src/main/java/app/jjg/zyjer/ui/ZoomableImageView.java` | Clase nueva: ajuste inicial, pellizco, arrastre, doble toque y accion accesible para alternar el zoom. |
| `app/src/main/java/app/jjg/zyjer/ventanasentrenar/VentanaEntrenamientoTarjetas.java` | Abre y cierra el visor desde la foto valida, usa la carga reducida en tarjetas, conserva la tarjeta y ediciones al girar y guarda los cambios pendientes al salir. |
| `app/src/main/java/app/jjg/zyjer/ventanascrear/VentanaEjercicios.java` | Conserva dia y filas sin guardar al girar; comparte las dimensiones de columnas con el XML y aplica alto minimo a los campos editables. |
| `app/src/main/java/app/jjg/zyjer/ventanasentrenar/VentanaEntrenar.java` | Aplica el alto tactil minimo a los botones de rutinas creados desde Java. |
| `app/src/main/java/app/jjg/zyjer/ventanasentrenar/VentanaDias.java` | Aplica el alto tactil minimo a los botones de dias creados desde Java. |
| `app/src/main/java/app/jjg/zyjer/ventanashistorial/VentanaBTejer.java` | Aplica el alto tactil minimo a los botones de ejercicios creados desde Java. |

### Manifest y layouts

| Archivo | Cambio |
|---|---|
| `app/src/main/AndroidManifest.xml` | Permite la rotacion de las pantallas activas que estaban bloqueadas en vertical. `VentanaRutEjerc`, sin navegacion activa desde `VentanaDias`, conserva el bloqueo anterior. |
| `app/src/main/res/layout/activity_ventana_entrenar.xml` | Reorganiza lista de rutinas, acciones y pie en contenido desplazable. |
| `app/src/main/res/layout/activity_ventana_dias.xml` | Hace desplazable la lista de dias y adapta titulo y pie. |
| `app/src/main/res/layout/activity_ventana_btejer.xml` | Hace desplazable la lista de ejercicios. |
| `app/src/main/res/layout/activity_calendario.xml` | Coloca calendario y acciones en una columna desplazable. |
| `app/src/main/res/layout/activity_ventana_ajuste.xml` | Reorganiza imagen, acciones y pie en una columna desplazable. |
| `app/src/main/res/layout/activity_ventana_historial.xml` | Adapta tabla y grafico al ancho disponible y permite desplazamiento vertical. |
| `app/src/main/res/layout/activity_ventana_pesaje.xml` | Adapta tabla, boton y grafico al ancho disponible y permite desplazamiento vertical. |
| `app/src/main/res/layout/activity_ventana_rut_ejerc.xml` | Ajusta el contenedor de la tabla y permite desplazamiento horizontal de sus columnas. |
| `app/src/main/res/layout/activity_ventana_ejercicios.xml` | Usa recursos compartidos para los anchos de columnas de la tabla. |
| `app/src/main/res/layout/activity_ventana_rutinas.xml` | Aplica margenes laterales adaptables al formulario. |
| `app/src/main/res/layout/activity_entrenamiento_tarjetas.xml` | Aplica alto minimo tactil a los botones de acciones. |
| `app/src/main/res/layout/item_entrenamiento_tarjeta.xml` | Cambia `centerCrop` por `fitCenter`, usa altura compartida y fondo oscuro para la foto, y amplia las superficies tactiles. |

### Recursos y especificacion

- `app/src/main/res/values/dimens.xml`: separacion, alto tactil, grafico, foto y anchos de tabla compartidos.
- `app/src/main/res/values-land/dimens.xml`, `values-w600dp/dimens.xml` y `values-w1240dp/dimens.xml`: variantes para orientacion horizontal y pantallas anchas.
- `spec/features/002-interfaz/spec.md`, `tasks.md` y `spec/constitution/roadmap.md`: criterios, seguimiento y estado final.

## Comportamiento y persistencia

- El visor se abre al tocar la imagen valida, sin cambiar las acciones de los botones de la tarjeta. Una imagen ausente o ilegible no abre el visor.
- El marco de todas las fotos de un mismo tipo de pantalla utiliza `exercise_image_height`. `fitCenter` muestra la foto completa y deja franjas oscuras cuando cambia la proporcion.
- La carga usa `BitmapFactory.Options.inSampleSize` segun el tamano de destino para evitar decodificar innecesariamente la resolucion original. El archivo guardado no se modifica.
- Al girar la pantalla de creacion se conservan las filas nuevas y el dia actual. En tarjetas se conserva la pagina visible y se vacia el guardado diferido al salir, por lo que un cambio pendiente puede escribirse antes de los 750 ms originales.
- No se modificaron `Modelo`, `ConexionSQLite`, tablas, columnas, consultas, migraciones, rutas almacenadas ni archivos originales de fotos.

## Validaciones realizadas

- `.\gradlew.bat :app:assembleDebug :app:testDebugUnitTest --offline --console=plain`: correcto tras los ultimos cambios de codigo.
- XML de layouts: analisis sintactico sin errores.
- `git diff --check`: sin errores de espacios; Git solo avisa sobre una futura conversion de LF a CRLF.
- Revision de archivos cambiados: no hay modificaciones en `database/`.
- Android Lint: el aviso `ClickableViewAccessibility` del visor se corrigio. El analisis global aun falla por un `MissingPermission` en `NotificacionesEntrenamiento.java:209`, ajeno a esta feature.
- El responsable confirmo el resultado visual en su dispositivo y acepto la entrega el 02/12/2026.

## Cobertura no registrada

No se documento una comprobacion independiente de cada ancho de 320, 360 y 411 dp, orientacion, formato de foto y archivo invalido de la matriz de `tasks.md`. Esas casillas permanecen sin marcar aunque el responsable acepto la validacion visual de su dispositivo como suficiente para esta entrega. No se utilizo emulador.

## Estado del arbol de trabajo

Los cambios de la feature permanecen sin commit. Los dos archivos Java nuevos de `ui/` siguen sin seguimiento en Git; el resto de archivos afectados aparece modificado. No se hizo staging, `reset` ni `checkout`.
