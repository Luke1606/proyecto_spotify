# Proyecto Spotify Clon

Este es un proyecto de aplicación de escritorio que simula algunas funcionalidades básicas de Spotify, permitiendo a los usuarios gestionar artistas, canciones, listas de reproducción y clientes.

> [Nota:] Desarrollé esto como un proyecto de la universidad pero para ese entonces ni siquiera conocía GitHub, por lo que nunca lo subí, luego de varios años recordé su existencia y decidí subirlo a un repositorio para guardarlo, por eso no se ven rastros de cambios ni nada de eso, por eso los commits son todos subiendo archivos, no implementando cambios.

## Funcionalidades

- **Gestión de Artistas:** Añadir, eliminar y listar artistas.
- **Gestión de Clientes:** Registrar, iniciar sesión, eliminar y listar clientes.
- **Gestión de Canciones:** Añadir y mostrar canciones.
- **Gestión de Listas de Reproducción:** Crear, eliminar, añadir y quitar canciones de listas de reproducción.
- **Interacción Cliente-Artista:** Los clientes pueden seguir y dejar de seguir artistas.
- **Generación de Informes:** Generación de informes de artistas, clientes y popularidad.
- **Persistencia de Datos:** Carga y guardado de datos mediante archivos CSV y binarios.

## Estructura del Proyecto

El proyecto sigue una arquitectura MVC (Model-View-Controller) básica en Java, organizada de la siguiente manera:

- `com.javeriana.model`: Contiene las clases de los modelos de datos (Artista, Cliente, Canción, Playlist, Usuario).
- `com.javeriana.controller`: Contiene la lógica de control para interactuar con los servicios y la vista (ArtistController, CustomerController, PlaylistController, SongController).
- `com.javeriana.service`: Contiene la lógica de negocio y la gestión de datos (ArtistService, CustomerService, PlaylistService, SongService, ReportGenerator).
- `com.javeriana.view`: Contiene las clases relacionadas con la interfaz de usuario (MainView, MenuView, etc.).
- `resources`: Contiene los archivos CSV utilizados para la carga inicial y persistencia de datos.

## Tecnologías Utilizadas

- Java
- Gradle (sistema de construcción)
- Archivos CSV para persistencia de datos
- Archivos binarios para persistencia de datos

## Cómo Ejecutar el Proyecto

1. **Clonar el repositorio:**

    ```bash
    git clone https://github.com/Luke1606/proyecto_spotify.git
    ```

2. **Navegar al directorio del proyecto:**

    ```bash
    cd proyecto_spotify/Spotify-master
    ```

3. **Compilar el proyecto con Gradle:**

    ```bash
    ./gradlew build
    ```

4. **Ejecutar la aplicación:**

    ```bash
    java -jar build/libs/Spotify-master.jar # (Puede variar el nombre del archivo JAR)
    ```

    O, si tienes un IDE como IntelliJ/Eclipse, puedes ejecutar la clase `Main` directamente.
