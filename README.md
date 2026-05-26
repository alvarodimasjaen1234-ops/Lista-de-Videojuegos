# Catálogo de Videojuegos - Proyecto JavaFX

Aplicación de recuperación de los temas 7 y 8 hecha con **JavaFX + Gradle** siguiendo el patrón **MVC**.

## Tema de la app
Una pequeña aplicación para gestionar un catálogo de videojuegos: añadir, eliminar, filtrar por género y ver un ranking ordenado por nota.

## Estructura del proyecto

```
JavaFXalvaroDimas/
├── build.gradle.kts          (config de Gradle, JavaFX 21)
├── settings.gradle.kts
└── src/main/
    ├── java/daw/tema8/
    │   ├── Ejemplo1.java                        (clase principal, extiende Application)
    │   ├── modelo/
    │   │   ├── Plataforma.java                  (enum)
    │   │   ├── Genero.java                      (enum)
    │   │   ├── Videojuego.java                  (record)
    │   │   └── Catalogo.java                    (clase con métodos funcionales: streams, lambdas, method references)
    │   └── controlador/
    │       └── VentanaController.java           (controlador FXML)
    └── resources/daw/tema8/
        └── ventana.fxml                         (vista diseñable con Scene Builder)
```

## Componentes que pide el enunciado

- ✅ Aplicación **MVC** en JavaFX
- ✅ Modelo con métodos de **programación funcional** (`stream`, `filter`, `map`, `sorted`, method references...)
- ✅ Más de 4 clases: `Plataforma` (enum), `Genero` (enum), `Videojuego` (record), `Catalogo` (clase), `Ejemplo1` (Application), `VentanaController`
- ✅ Vista hecha con **FXML** (se puede abrir en Scene Builder)
- ✅ Una sola ventana
- ✅ Controles incluidos: TextFields, Labels, ComboBox (3), ListView, TableView, Botones (5)
- ✅ Controlador con la lógica que conecta vista y modelo

## Cómo abrir el proyecto en IntelliJ IDEA

1. Abrir IntelliJ IDEA.
2. **File → Open** y seleccionar la carpeta `JavaFXalvaroDimas`.
3. IntelliJ detecta el `build.gradle.kts` y pregunta si quieres importarlo como proyecto Gradle. Decir que **sí (Trust Project)**.
4. Esperar a que descargue Gradle y JavaFX 21 (la primera vez tarda un par de minutos).
5. Para ejecutar: en la pestaña **Gradle** (lateral derecho) ir a `Tasks → application → run`. O bien abrir `Ejemplo1.java` y darle al play verde.

> Si el archivo `build.gradle.kts` aparece en rojo es porque el proyecto todavía no se ha importado como proyecto Gradle. Pulsa el icono del elefante (Reload Gradle Project) o cierra y vuelve a abrir IntelliJ con la opción "Open" sobre la carpeta.

## Cómo ejecutar desde la terminal

Si tienes Gradle instalado en el sistema:

```bash
gradle run
```

## Editar la interfaz con Scene Builder

Abrir el archivo `src/main/resources/daw/tema8/ventana.fxml` con **Scene Builder** para modificar la interfaz visualmente.
