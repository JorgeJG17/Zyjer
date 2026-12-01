# Tech stack y convenciones

## Tecnologías

- **Lenguaje:** Java, XML layouts
- **Framework / runtime:** Android SDK / AndroidX / Android Runtime (ART)
- **IDE** Android Studio
- **Base de datos:** SQL con SQLite
- **Tests:** <p. ej. Vitest / no hay suite — cómo se valida>
- **Despliegue:** <dónde y cómo se publica>
- **Sistema de compilación** Gradle (Kotlin DSL)

## Archivos / módulos clave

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

## Libreías adicionales

- MPAndroidChart (3.1.0) — Gráficos.
- Material CalendarView (2.0.1) — Calendario.
- ThreeTenABP (1.2.1) — Gestión de fechas.
- ViewPager2 (1.1.0) — Navegación entre tarjetas de entrenamiento.

## Modelo de datos / dominio

- `tlejercicios.peso` — El valor que almacenamos en integer son Kilogramos.

## Convenciones

- [Estilo de nombres; camelCase para variables y funciones. Y PascalCase para clases]
- [Dónde van los tests (sin ubicación aún)]
- [Manejo de errores (sin ubicación aún)]
- [Patrón a seguir, utilizar comentarios en Java o Xml para explicar brevemente una nueva función o un cambio realizado (se comentan los cambios o decisiones cuya intención no resulte evidente), en los comentarios no podemos usar ni 'ñ' ni 'tildes'. No ponemos tildes, y en vez de poner 'ñ' usamos doble 'n']

## Estilo visual

- Estilo pixel art, estilo retroo gamer y estilo halloween minimalista,

## Límites duros

- Regla de seguridad, preguntar siempre antes de aplicar algún cambio en las clases Modelo y ConexionSQLite
- Si surge, plantear una migración de datos de una tabla a otra nueva, de una base de datos a otra, etc. Siempre preguntar y crear un plan solo para eso.
