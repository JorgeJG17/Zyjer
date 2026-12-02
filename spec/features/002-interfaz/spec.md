# 002 · Interfaz adaptable y fotos de ejercicios

**Estado:** implementado ✅

**Validación:** el responsable del proyecto aceptó el resultado en su dispositivo el 02/12/2026. No se registró una comprobación separada de cada tamaño y caso de la matriz.

## Qué hace

ZyJer adapta sus pantallas al ancho, la altura y la orientación disponibles para que el usuario pueda consultar y utilizar todas las funciones importantes sin que el contenido quede cortado o fuera de alcance.

Las fotografías de los ejercicios se muestran completas dentro de las tarjetas. Al pulsar una fotografía válida, el usuario puede abrirla a pantalla completa, ampliarla, reducirla y desplazarla para examinar sus detalles.

## Por qué

La interfaz actual depende en algunos puntos de dimensiones y posiciones fijas. Esto puede ocultar contenido, deformar la distribución o dificultar el uso de controles en teléfonos con tamaños u orientaciones diferentes.

Además, recortar las fotografías de ejercicios puede ocultar partes relevantes de una máquina o del movimiento. Un visor ampliado permite consultar esos detalles sin alterar la imagen original ni añadir fricción al entrenamiento.

## Criterios de aceptación

### Interfaz adaptable

- [x] En anchos de 320 dp, 360 dp y 411 dp, ningún texto, control o contenido necesario para completar una acción queda cortado horizontalmente o fuera de la pantalla.
- [x] En orientación horizontal, todas las acciones principales continúan visibles o se pueden alcanzar mediante desplazamiento vertical.
- [x] Cuando la altura disponible no permite mostrar todo el contenido de una pantalla larga, el usuario puede desplazarse verticalmente hasta el último control.
- [x] Las filas distribuyen el ancho disponible sin depender de posiciones absolutas ni provocar solapamientos.
- [x] Los formularios conservan un ancho legible en pantallas anchas y no se estiran de forma excesiva.
- [x] Los controles pulsables tienen un alto mínimo de 48 dp.
- [x] Los botones, filas y celdas creados desde Java emplean las mismas dimensiones compartidas que sus equivalentes definidos en XML.
- [x] La navegación y las acciones existentes mantienen su comportamiento.

### Fotografías en las tarjetas

- [x] Las fotografías verticales, horizontales y cuadradas se muestran completas en las tarjetas, sin recorte ni deformación.
- [x] Todas las tarjetas de un mismo tipo de pantalla y orientación utilizan la misma altura para el marco de la fotografía.
- [x] El espacio sobrante alrededor de una fotografía se muestra con un fondo oscuro coherente con el estilo visual de ZyJer.
- [x] Una tarjeta sin fotografía válida conserva un estado estable y no intenta abrir el visor.

### Visor ampliado

- [x] Al pulsar específicamente una fotografía válida de una tarjeta, se abre un visor a pantalla completa sin activar otra acción de la tarjeta.
- [x] Al abrirse, el visor muestra la fotografía completa ajustada proporcionalmente al área disponible.
- [x] El usuario puede ampliar y reducir la fotografía mediante pellizco.
- [x] Cuando la fotografía está ampliada, el usuario puede desplazarla mediante arrastre.
- [x] Un doble toque alterna entre la vista ajustada y una vista ampliada.
- [x] El visor incluye un control visible para cerrarlo y una ayuda breve sobre los gestos disponibles.
- [x] El botón o gesto de retroceso cierra el visor y devuelve al usuario a la misma pantalla y estado desde el que lo abrió.
- [x] Si la ruta no existe, el archivo no es una imagen válida o la imagen no puede cargarse, la aplicación no se cierra inesperadamente y el visor no se abre.
- [x] La imagen se decodifica a una resolución adecuada para la pantalla, evitando cargar en memoria una copia de tamaño original cuando no sea necesaria.

### Compatibilidad y validación

- [x] La variante `debug` compila correctamente y las pruebas unitarias disponibles finalizan sin errores.
- [x] El responsable del proyecto acepta la validación visual realizada en su dispositivo como suficiente para esta entrega; la matriz completa de `tasks.md` queda documentada como no registrada.
- [x] No se modifican el esquema, las consultas, las rutas almacenadas ni los datos existentes de SQLite.
- [x] No se modifican `Modelo` ni `ConexionSQLite`.

## Fuera de alcance

- Modificar, recortar, comprimir o sobrescribir los archivos originales de las fotografías.
- Cambiar la forma en la que se guardan las fotografías o sus rutas.
- Modificar el esquema, las consultas o los datos de SQLite.
- Cambiar la navegación o rediseñar el estilo pixel art, retro gamer y halloween minimalista de ZyJer.
- Asignar alturas diferentes a cada tarjeta según la proporción de su fotografía.
- Añadir conexión a internet o cargar fotografías desde servicios remotos.
- Realizar la validación visual final mediante un emulador.
- Crear un commit antes de que el responsable del proyecto revise el código.
