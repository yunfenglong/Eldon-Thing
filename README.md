### Eldon Thing — CLI game (OOD Assignment)

Eldon Thing is a command-line, turn-based game built on the text-engine to demonstrate Object-Oriented Design principles. You navigate a tile-based world, interact with terrain, and battle/avoid creatures using a menu-driven interface.

### Requirements
- Java 11 or newer (JDK)
- macOS/Linux/Windows terminal

### Entry point
- Main class: `game.Application` at `src/game/Application.java`

### Build and run (macOS/Linux)
```bash
mkdir -p out
find src -name "*.java" > sources.txt
javac -encoding UTF-8 -d out @sources.txt
java -cp out game.Application
```

### Run from an IDE
- Open the folder as a Java project, mark `src` as a source root, and run `game.Application`.

### Gameplay basics
- The game is menu-driven. Each turn, select numbered options to move, act, or interact.
- The world is ASCII-rendered; actors, items, and terrain appear as characters.

### Notes
- This project is part of FIT2099 (Object-Oriented Design). It uses the provided engine under `src/edu/monash/fit2099/engine`.