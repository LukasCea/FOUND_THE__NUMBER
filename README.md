The game generates a random number between `0` and `100`.
The player has `5` attempts to guess it.
After each attempt, the game shows whether the guess is above or below the target.
Repeated numbers are blocked in the same match.
Player scores are saved and displayed in a ranking.

## Features
- JavaFX graphical interface
-  Input validation with custom exceptions
- Light and dark theme toggle
- Persistent player ranking using binary serialization
- Duplicate guess protection within one game
- Automatic game reset after win or loss
## Project Structure`src/main/kotlin/Main.kt`Application entry point.

`src/main/kotlin/view/VistaEncuentraNumero.kt`Main JavaFX UI.

`src/main/kotlin/controller/ControladorNumeroRandom.kt`Game flow, ranking loading and saving, and player management.

`src/main/kotlin/model/EsdevinarNumero.kt`Core guessing game logic.

`src/main/kotlin/model/Jugador.kt`Player model and score calculation.

`src/main/kotlin/model/TemaVentana.kt`Window theme enum.

`src/main/kotlin/exception/exceptionNoNumeroValido.kt`Exception for invalid number input.

`src/main/kotlin/exception/exceptionNumeroForaRang.kt`Exception for out of range number input.

`src/main/kotlin/util/ConsoleColors.kt`ANSI console color constants.

## Requirements- JDK `17` or higher- Gradle- JavaFX runtime## Run```bash./gradlew run```

## Build```bash./gradlew build```

## Tests```bash./gradlew test```

## Data PersistenceThe ranking is stored in:

`files/rankingUsuaris.bin`

If the file does not exist, it is created automatically when data is saved.

## NotesThe current ranking storage uses Java serialization with `ObjectInputStream` and `ObjectOutputStream`.
If class structure changes, old serialized data may become incompatible.


## Interface view model
<img width="484" height="480" alt="image" src="https://github.com/user-attachments/assets/f5dfb81e-40ac-4661-aeab-9ed2262727f7" />
