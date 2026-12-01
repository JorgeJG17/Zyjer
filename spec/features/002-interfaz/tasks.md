# 002 · Interfaz adaptable y fotos de ejercicios — Tareas

_Checklist accionable derivada del `plan.md`. Las tareas se ejecutarán en orden y se marcarán `[x]` al completarse._

## 1. Preparación y alcance

- [ ] Inventariar los layouts XML de las pantallas activas e identificar medidas fijas, posiciones absolutas, contenido que pueda desbordarse y controles con un alto táctil inferior a 48 dp.
- [ ] Inventariar los botones, filas, celdas, gráficos y vistas de imagen creados o dimensionados desde Java.
- [ ] Registrar qué pantallas ya contienen componentes desplazables para evitar desplazamientos anidados incompatibles.
- [ ] Identificar el comando Gradle de compilación `debug` y los comandos de pruebas disponibles antes de modificar la interfaz.
- [ ] Confirmar qué acción realiza actualmente cada tarjeta de entrenamiento y reservar la pulsación de la fotografía para el visor sin alterar dicha acción.

## 2. Sistema compartido de dimensiones

- [ ] Definir recursos compartidos para márgenes, separaciones, alto mínimo táctil, gráficos, ancho máximo de contenido y altura de fotografías.
- [ ] Crear variantes de los recursos para orientación horizontal y pantallas anchas mediante los calificadores Android adecuados.
- [ ] Comprobar que `exercise_image_height` sea la única fuente de altura del marco de fotografías de las tarjetas.
- [ ] Sustituir en Java los valores de tamaño duplicados por los recursos compartidos correspondientes.

## 3. Adaptación de pantallas

- [ ] Sustituir anchos y altos fijos por `match_parent`, contenido ajustable, pesos o restricciones de `ConstraintLayout`, según corresponda en cada layout inventariado.
- [ ] Eliminar posiciones absolutas que puedan provocar solapamientos o dejar controles fuera de pantalla.
- [ ] Limitar el ancho del contenido de formularios en pantallas anchas y mantenerlo centrado.
- [ ] Incorporar `NestedScrollView` solo en pantallas largas que necesiten desplazamiento y cuya jerarquía sea compatible.
- [ ] Evitar envolver innecesariamente en `NestedScrollView` listas u otros componentes que ya gestionen su propio desplazamiento.
- [ ] Aplicar un alto mínimo de 48 dp a todos los controles pulsables inventariados.
- [ ] Adaptar los botones, filas y celdas creados desde Java para que respeten el ancho disponible y las dimensiones compartidas.
- [ ] Revisar que los cambios no alteren la navegación ni las acciones existentes.

## 4. Fotografías en tarjetas

- [ ] Actualizar `item_entrenamiento_tarjeta.xml` para mostrar las fotografías proporcionalmente con `fitCenter`, sin recorte ni deformación.
- [ ] Aplicar al marco de la fotografía la altura definida por `exercise_image_height` y un fondo oscuro para las franjas sobrantes.
- [ ] Verificar que todas las tarjetas del mismo tipo de pantalla y orientación mantengan la misma altura de fotografía.
- [ ] Mantener intactos el guardado de fotografías, las rutas existentes y la integración con SQLite.

## 5. Visor ampliado

- [ ] Implementar un visor a pantalla completa que se abra al pulsar específicamente una fotografía válida de una tarjeta.
- [ ] Validar la existencia y legibilidad de la fotografía antes de abrir el visor; ante una ruta ausente o un archivo inválido, conservar la pantalla actual sin provocar un cierre inesperado.
- [ ] Mostrar inicialmente la fotografía completa con escala proporcional dentro del área disponible.
- [ ] Implementar ampliación y reducción con pellizco, desplazamiento con arrastre y alternancia entre ajuste y zoom con doble toque.
- [ ] Añadir un control de cierre visible y una ayuda breve sobre los gestos disponibles.
- [ ] Hacer que la acción de retroceso cierre el visor y restaure la pantalla y el estado anteriores.
- [ ] Decodificar la fotografía según las dimensiones de la pantalla para limitar el consumo de memoria sin modificar el archivo original.

## 6. Validación automática

- [ ] Compilar la variante `debug` con el comando Gradle identificado.
- [ ] Ejecutar las pruebas unitarias disponibles y registrar cualquier limitación si el proyecto no dispone de ellas.
- [ ] Confirmar mediante la revisión de cambios que no se han modificado `Modelo`, `ConexionSQLite`, el esquema, las consultas ni las rutas almacenadas de SQLite.

## 7. Validación visual manual

- [ ] En Android Studio, revisar cada pantalla inventariada con un ancho de 320 dp en orientación vertical y horizontal.
- [ ] En Android Studio, revisar cada pantalla inventariada con un ancho de 360 dp en orientación vertical y horizontal.
- [ ] En Android Studio, revisar cada pantalla inventariada con un ancho de 411 dp en orientación vertical y horizontal.
- [ ] En una configuración de pantalla ancha, confirmar que los formularios conservan un ancho legible y centrado.
- [ ] En cada configuración, comprobar que el último control de las pantallas largas sea accesible mediante desplazamiento.
- [ ] En cada configuración, comprobar que no existan recortes, solapamientos ni controles inaccesibles.
- [ ] Probar una fotografía vertical, una horizontal y una cuadrada en la tarjeta y en el visor; la máquina o ejercicio debe verse completo.
- [ ] Probar una ruta ausente, un archivo ilegible y un archivo que no sea una imagen; ninguno debe abrir el visor ni cerrar inesperadamente la aplicación.
- [ ] Confirmar que pellizco, arrastre, doble toque, cierre visible y retroceso funcionen en el visor.
- [ ] Confirmar que la navegación y las acciones previas de las tarjetas y pantallas no hayan cambiado.

## 8. Cierre

- [ ] Validar todos los criterios de aceptación de `spec.md`.
- [ ] Solicitar la revisión del código al responsable del proyecto antes de crear cualquier commit.
- [ ] Tras la aprobación e implementación completa, mover la feature a "Hecho" en `../../constitution/roadmap.md`.

## Mantenimiento

- [ ] Al añadir o modificar una pantalla, comprobar 320 dp, 360 dp, 411 dp, orientación horizontal y accesibilidad mediante desplazamiento.
- [ ] Al añadir una vista dinámica desde Java, utilizar los recursos de dimensiones compartidos en lugar de valores fijos duplicados.
- [ ] Al cambiar la presentación de fotografías, volver a probar formatos vertical, horizontal y cuadrado, además de rutas o archivos inválidos.
