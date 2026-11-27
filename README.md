# Registro de Indicencias - Practica Formativa

## Proposito
Aplicacion movil desarrollada para el registro y gestion de incidencias de equipos

## Herramientas utilizadas
- **IDE:** Android Studio
- **Lenguaje:** Kotlin
- **UI Framework:** Jetpack Compose
- **Control de versiones:** Git y GitHub

## Estado actual del proyecto
- Configuracion inicial del proyecto Android.
- Interfaz grafica basica con pantalla de inicio.
- Componentes visuales y campos de entrada.
- Soporte para desplazamiento vertical en orientacion horizontal.
- Manejo de estado basico con 'remember' y 'mutableStateOf' para captura de datos
- Configuración de teclado IME con capitalización de oraciones (`Sentences`), salto de foco (`ImeAction.Next`) y ocultamiento automático (`ImeAction.Done`).
- Interacción táctil en selector de criticidad (*Baja*, *Media*, *Alta*) con retroalimentación visual perimetral y tonal mediante `Card` y `clickable`.
- **Integración de Sensores de Movimiento:**
    - Consulta de disponibilidad y consumo de hardware mediante `SensorManager` y `Sensor.TYPE_ACCELEROMETER`.
    - Escucha reactiva en tiempo real de los ejes espaciales $X, Y, Z$ mediante `SensorEventListener`.
    - Control de ciclo de vida seguro mediante `DisposableEffect` para registrar el listener al entrar a la vista y liberarlo obligatoriamente (`unregisterListener`) al abandonarla, evitando fugas de memoria y consumo innecesario de batería.
    - Tarjeta de diagnóstico de hardware en interfaz que interpreta la aceleración total del dispositivo para alertar sobre reposo o posibles impactos/caídas.
    - Manejo preventivo para dispositivos sin sensor compatible (`sensor == null`).
- Integracion de Callbacks y estudio del ciclo de vida de la aplicacion.
- Uso de `rememberSaveable` para la conservacion de estado.
- Uso e implementacion de `viewModel` como remplazo de `rememberSaveable` para la conservacion de estado de las varibles principales.
- Persistencia local con Room: Almacenamiento de incidencias en base de datos SQLite local (`AppDatabase`, `Incidencia` y `IncidenciaDao`) que se mantiene al cerrar y reabrir la aplicación.
- Operaciones CRUD completas: Creación, listado reactivo con `Flow`, consulta por `id`, actualización y eliminación de registros.
- Vista de detalle y confirmación: Al seleccionar una incidencia se abre su detalle para editar título, descripción o prioridad, e incluye un cuadro de diálogo de confirmación antes de eliminar.
- Separación de interfaz y estado: Tarjetas independientes para **Actividad reciente** y **Equipos reportados**, con `IncidenciaViewModel` como fuente de estado y `rememberSaveable` para conservar la selección y los cambios en edición al rotar la pantalla.
## Como ejecutar el proyecto
1. Clonar este repositorio o descargarlo como zip
2. Abrir la carpeta en **Android Studio**
3. Esperar a que **Gradle** sincronice las dependencias automaticas
4. Ejecutar la aplicacion en un emulador AVD o dispositivo fisico

--------------------

**Alumna:** Jacqueline Beatriz Serrano Robles
**Asignatura:** Tecnicas de Produccion Industrial de Software I (Ciclo 02-2026)
**Institucion:** Universidad Tecnologica de El Salvador