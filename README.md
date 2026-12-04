# visualMod

# VisualMod

Mod de Minecraft desarrollado con **Java, Fabric y Minecraft 1.26.3**, como proyecto académico para la asignatura de Computación Visual.

## Requisitos

- Java JDK 21.
- Java IDE (Recomendado IntelliJ)
- Gradle (incluido mediante Gradle Wrapper).
- Minecraft 1.26.3.
- Fabric Loader.

## Instalación

1. Clonar el repositorio:

   ```bash
   git clone URL_DEL_REPOSITORIO
   ```

2. Entrar a la carpeta del proyecto:

   ```bash
   cd NOMBRE_DE_LA_CARPETA
   ```

3. Abrir el proyecto desde la IDE.

4. Esperar a que Gradle descargue las dependencias y configure el proyecto.

## Ejecutar el mod en desarrollo

Desde la terminal integrada de IntelliJ, ejecutar:

```bash
./gradlew runClient
```

Esto compila el proyecto y abre una instancia de Minecraft con el mod cargado.

Una vez abierto el juego, se puede crear un mundo nuevo para probar las funcionalidades implementadas.

## Compilar el mod

Para generar el archivo `.jar`, ejecutar:

```bash
./gradlew build
```

El archivo compilado se encontrará en:

```text
build/libs/
```

## License

This template is available under the CC0 license. Feel free to learn from it and incorporate it in your own projects.
