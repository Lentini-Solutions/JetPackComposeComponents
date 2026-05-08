# JC Components

Aplicacion Android desarrollada con **Jetpack Compose** para mostrar, practicar y reutilizar componentes modernos de interfaz construidos con **Material 3**.

El proyecto esta pensado como una base educativa para aprender composables, manejo de estado en Compose, layouts, formularios, validaciones simples y eventos de UI dentro de una app Android nativa.

## Objetivo del proyecto

`JC Components` funciona como una demo interactiva de componentes visuales en Compose. Sirve para:

- aprender la estructura basica de una app Android con Compose;
- probar componentes de Material 3 en un caso real;
- revisar manejo de estado con `remember` y callbacks;
- usar elementos como `Scaffold`, `BottomAppBar`, `FloatingActionButton`, `Card`, `OutlinedTextField`, `Switch`, `Checkbox`, `Slider`, `SegmentedButton`, `Badge` y `AlertDialog`;
- cargar imagenes remotas con `GlideImage`.

## Que hace la app

La pantalla principal concentra una serie de ejemplos de componentes y comportamiento UI:

- barra inferior con menu y accion de salida;
- `Snackbar` y `Toast` para feedback al usuario;
- `FloatingActionButton` con posicion dinamica y animacion de visibilidad;
- tarjeta de contenido con imagen, descripcion y acciones;
- formulario con email, URL e input de password;
- validacion basica de URL;
- carga remota de imagenes con Glide Compose;
- switch para habilitar/deshabilitar la password y mostrar/ocultar el FAB;
- chip interactivo, slider, botones segmentados y badge de notificaciones;
- dialogo modal disparado desde la interfaz.

## Arquitectura actual

El proyecto hoy tiene una arquitectura **simple, de una sola capa de presentacion**, adecuada para aprendizaje y ejemplos UI.

### Estructura general

```text
app/
 └── src/main/
     ├── java/com/example/jccomponents/
     │   ├── MainActivity.kt
     │   ├── ContentScrollingScreen.kt
     │   └── ui/theme/
     │       ├── Theme.kt
     │       ├── Color.kt
     │       └── Type.kt
     ├── res/
     │   ├── drawable/
     │   ├── values/
     │   └── xml/
     └── AndroidManifest.xml
```

### Responsabilidades

- `MainActivity.kt`
  Punto de entrada de la app. Configura `enableEdgeToEdge()`, aplica el tema y monta el `Scaffold` principal con `BottomAppBar`, `SnackbarHost`, `FloatingActionButton` y `AlertDialog`.

- `ContentScrollingScreen.kt`
  Contiene `ContentView`, que renderiza la pantalla principal y centraliza la mayoria de los componentes Compose y su estado local.

- `ui/theme/`
  Define el tema de la app con Material 3, colores y tipografia.

- `res/values/`
  Contiene strings, dimensiones, colores y temas XML complementarios.

### Patron de comunicacion UI

La pantalla usa un flujo simple basado en callbacks:

1. `MainActivity` renderiza `ContentMain`.
2. `ContentMain` administra estado de pantalla general, snackbar, FAB y dialogo.
3. `ContentView` emite eventos hacia arriba mediante `onContentEvent`.
4. La capa superior decide si mostrar mensajes, cambiar visibilidad del FAB o abrir dialogos.

Este enfoque es valido para un proyecto educativo pequeno. Si el proyecto creciera, convendria migrar a una arquitectura por capas con `ViewModel`, casos de uso y estado UI desacoplado.

## Stack tecnologico

- Kotlin
- Android SDK
- Jetpack Compose
- Material 3
- ConstraintLayout Compose
- Glide Compose
- Gradle Kotlin DSL

## Configuracion relevante

- `minSdk`: 24
- `targetSdk`: 36
- `compileSdk`: 36
- Java: 11

## Dependencias principales

- `androidx.activity:activity-compose`
- `androidx.compose.material3:material3`
- `androidx.compose.material:material-icons-extended`
- `androidx.constraintlayout:constraintlayout-compose`
- `com.github.bumptech.glide:compose`

## Como ejecutar el proyecto

1. Abrir el proyecto en Android Studio.
2. Sincronizar Gradle.
3. Ejecutar la app en un emulador o dispositivo fisico con Android 7.0 o superior.

## Enfoque educativo

Este repositorio esta orientado a:

- estudiantes de Android;
- practica de Jetpack Compose;
- demostraciones de componentes UI;
- ejemplos de manejo de estado local y eventos visuales.

No esta estructurado como producto final de produccion ni como libreria reutilizable publicada.

## Mejoras sugeridas

Algunas evoluciones razonables para una siguiente etapa:

- incorporar `ViewModel` y `StateFlow`;
- separar componentes en archivos por responsabilidad;
- agregar tests de UI con Compose;
- modelar eventos y estado con clases selladas;
- extraer componentes reutilizables;
- agregar navegacion si la app crece a multiples pantallas.

## Licencia

Este proyecto se distribuye bajo una licencia de **uso educativo**. Se permite su uso para aprendizaje, practica personal, estudio academico y demostraciones no comerciales.

Los detalles completos estan en el archivo [LICENSE](LICENSE).
