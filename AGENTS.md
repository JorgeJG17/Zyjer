# ZyJer
Es un proyecto creado para ayudarte a organizar y seguir tus rutinas de entrenamiento de forma simple, rápida y desde tu móvil. Nace de una necesidad personal: eliminar la fricción en el gimnasio. Mientras que las aplicaciones comerciales se han vuelto pesadas, llenas de publicidad y dependientes de una conexión a internet, ZyJer apuesta por la velocidad radical y la privacidad total. Dirigido a personas que quieren entrenar sin distracciones.

## Stack
- Lenguaje: Java, XML layouts
- Framework / runtime: Android SDK / AndroidX / Android Runtime (ART)
- Base de datos: SQL con SQLite

## Comandos
- (Sin comandos aún)
## Estructura del proyecto
- `app\src\main\java\app\jjg\zyjer` — Código principal, donde se encuentra el resto de carpetas y MainActivity(en desuso) y ventanaAjuste
- `calendario/` — Contiene las clases: Calendario y CalendarioDecorator
- `database/` — Contiene las clases: CaledarTL, EjerciciosTL, HistorialTL, PesajeTL, RutinasTL y las   clases de conexión con la base de datos; ConexionSQLite y Modelo 
- `eventos/` — En desuso
- `notificaciones/` — Contiene las clases: NotificacionesEntrenamiento y RecordatorioEntrenamientoReceiver
- `pesaje/` — Contiene la clase: ventanaPesaje
- `ui/` — Contiene las clases: ResponsiveUi y ZoomableImageView
- `ventanascrear/` — Contiene las clases: ventanaEjercicios y ventanaRutinas
- `ventanasentrenar/` — Contiene las clases: ventana_dias, ventana_entrenar (Main), ventanaEntrenamientoTarjetas, ventanaRutEjerc
- `ventanashistorial/` — Contiene las clases: ventanaBTejer, ventanaHistorial

## Convenciones
- [Estilo de nombres; camelCase para variables y funciones. Y PascalCase para clases]
- [Dónde van los tests (sin ubicación aún)]
- [Manejo de errores (sin ubicación aún)]
- [Patrón a seguir, utilizar comentarios en Java o Xml para explicar brevemente una nueva función o un cambio realizado (se comentan los cambios o decisiones cuya intención no resulte evidente), en los comentarios no podemos usar ni 'ñ' ni 'tildes'. No ponemos tildes, y en vez de poner 'ñ' usamos doble 'n']

## No hagas
- Regla de seguridad, preguntar siempre antes de aplicar algún cambio en las clases Modelo y ConexionSQLite
- Si surge, plantear una migración de datos de una tabla a otra nueva, de una base de datos a otra, etc. Siempre preguntar y crear un plan solo para eso.

## Flujo de trabajo
- Para tareas pequeñas, localizadas y de bajo riesgo, se puede actuar sin presentar un plan previo.
- Antes de realizar una tarea grande o no trivial, propón un plan claro y espera mi aprobación antes de modificar archivos.
- Se considera una tarea grande o no trivial aquella que afecta a varios archivos, cambia el comportamiento principal, modifica la arquitectura, la navegación, la base de datos o puede introducir riesgos importantes.
- Si proporciono mi propio plan, revísalo antes de actuar. Indica posibles problemas, riesgos, dudas y mejoras. Después, espera mi confirmación antes de ejecutarlo, aunque el plan parezca correcto.
- Una vez aprobado un plan, síguelo. Si durante la implementación necesitas desviarte de forma importante, detente, explica el motivo y solicita una nueva confirmación.
- Al terminar una tarea, haces una lista para decirme qué cambiaste o implementaste para que lo
revise, indicando clases y líneas.
- Si no estás seguro al 80%, pregunta. No inventes.

## Documentación
- La especificación técnica y de producto vigente está en `spec/`.
- Antes de planificar o implementar una feature, revisar `spec/constitution/` y su carpeta correspondiente en `spec/features/`.
- La documentación de Notion (“Documentación de ZyJer”) es únicamente documentación humana y no debe utilizarse como fuente de requisitos técnicos.
- Si existe conflicto, prevalece siempre `spec/`.