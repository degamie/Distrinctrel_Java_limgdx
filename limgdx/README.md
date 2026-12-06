# Districtrel (LibGDX desktop build)

Districtrel is a LibGDX 2D collection game. Move the squirrel with the arrow keys or **W/A/S/D**, collect five nuts, then reach the right edge of the screen to advance to the next level.

## Requirements

- JDK 17 or newer (JDK 21 is suitable).
- Internet access for the first Gradle run so the Gradle wrapper and Maven dependencies can be downloaded.
- A desktop environment with working graphics drivers/OpenGL for the LWJGL3 window.

The source is compiled for Java 11 bytecode while Gradle itself runs on JDK 17+.

## Run on Windows

1. Extract the project folder.
2. Open the folder containing `gradlew.bat`.
3. Double-click `run-windows.bat`, or run this from Command Prompt:

   ```bat
   gradlew.bat :lwjgl3:run
   ```

## Build a runnable desktop JAR

Run `build-windows.bat`, or execute:

```bat
gradlew.bat :lwjgl3:dist
```

The executable JAR is written to:

```text
lwjgl3\build\libs\Districtrel-1.0.0.jar
```

Run it with:

```bat
java -jar lwjgl3\build\libs\Districtrel-1.0.0.jar
```

## Run on Linux or macOS

```bash
./gradlew :lwjgl3:run
```

To build the desktop JAR:

```bash
./gradlew :lwjgl3:dist
```

## Controls

- **Arrow keys** or **W/A/S/D**: move.
- Collect five nuts to unlock the finish condition.
- Reach the right edge to start the next level.

## Notes

- The LWJGL3 desktop launcher is the supported run target in this project.
- Game resources are loaded from the root `assets/` directory and packaged with the desktop module.
- The first build requires network access for Gradle and dependency downloads.
