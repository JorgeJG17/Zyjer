# 002 · Interfaz adaptable y fotos de ejercicios

## Resumen

Adaptar toda la interfaz de ZyJer para que se vea y se pueda usar correctamente en cualquier telefono Android, sin depender de un tamano concreto de pantalla. Como parte de la tarea, las fotos de ejercicios deben mostrarse completas en sus tarjetas y poder ampliarse cuando el usuario lo necesite.

## Objetivos

- Reemplazar anchos, altos y posiciones fijas que puedan cortar contenido o dejarlo fuera de pantalla.
- Mantener una estructura clara en pantallas pequenas, anchas y en horizontal.
- Asegurar que todos los controles importantes sigan siendo accesibles mediante desplazamiento cuando la altura disponible no sea suficiente.
- Mantener la maquina o el ejercicio completo visible en la tarjeta, aunque queden franjas vacias.
- Permitir examinar una foto con mas detalle sin modificar el archivo original.

## Cambios previstos

### Distribucion adaptable

- Definir dimensiones compartidas para margenes, separaciones, alto minimo tactil, graficos y fotos de ejercicio.
- Crear variantes de dichas dimensiones para orientacion horizontal y pantallas anchas.
- Sustituir medidas fijas por `match_parent`, restricciones de `ConstraintLayout`, pesos en filas y alturas segun contenido cuando corresponda.
- Limitar el ancho del contenido en pantallas grandes para que los formularios no queden excesivamente estirados.
- Usar `NestedScrollView` en pantallas con formularios, tablas o listas largas. Su funcion sera permitir desplazarse verticalmente si el contenido no cabe; no repartira el espacio entre botones.
- Garantizar un alto minimo de 48 dp para controles pulsables.
- Aplicar las mismas medidas adaptables a botones, filas y celdas creados desde Java.

### Fotos en tarjetas de ejercicio

- En `item_entrenamiento_tarjeta.xml`, usar escala proporcional sin recorte (`fitCenter`) en lugar de `centerCrop`.
- Mantener `exercise_image_height` como unica fuente de altura del marco de la imagen, con valores por tipo de pantalla y orientacion.
- Aplicar un fondo oscuro al marco para integrar las franjas que aparezcan por diferencias de proporcion.
- Mantener intactos el guardado de fotos, las rutas existentes y la base de datos SQLite.

### Visor ampliado de fotos

- Al pulsar una tarjeta que tenga foto asignada, abrir un visor a pantalla completa.
- Mostrar la foto inicialmente ajustada completa al area disponible.
- Permitir ampliar y reducir con pellizco, desplazar con arrastre y alternar entre ajuste y zoom con doble toque.
- Incluir un control visible para cerrar el visor y una breve ayuda de uso.
- Cargar la imagen a una resolucion adecuada para la pantalla para evitar un consumo de memoria innecesario.
- No abrir el visor cuando no exista una foto valida para el ejercicio.

## Validacion

- Compilar la variante debug y ejecutar las pruebas unitarias disponibles.
- Comprobar manualmente fotos verticales, horizontales y cuadradas: la maquina debe verse completa en la tarjeta y en el visor.
- Revisar los anchos de 320 dp, 360 dp y 411 dp, asi como orientacion horizontal.
- Confirmar que las pantallas largas siguen siendo desplazables, que los controles no quedan ocultos y que la navegacion existente no cambia.
- Confirmar que no hay cambios en el esquema, consultas ni datos de SQLite.

## Decisiones y limites

- Se prioriza mostrar la foto completa frente a llenar todo el recuadro.
- Todas las tarjetas usan la misma altura de imagen en un mismo tipo de dispositivo; no se adapta la altura individualmente a cada foto.
- Las franjas sobrantes de la imagen seran oscuras para conservar la estetica actual.
- No se usara emulador como parte de esta tarea; la comprobacion visual final se realizara en Android Studio por el responsable del proyecto.
- No se realizara ningun commit hasta que el codigo sea revisado.
