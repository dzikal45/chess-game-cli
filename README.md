# Chess Game CLI

A two-player chess game for the terminal, written in Java. Players take turns entering a source square and a destination square using numeric board coordinates.

## Requirements

- Java Development Kit (JDK) 17 or later

## Run

From the project root, compile the source files and start the application:

```powershell
javac -d target\classes (Get-ChildItem -Recurse src\main\java -Filter *.java | ForEach-Object FullName)
java -cp target\classes com.chess.Main
```

## How to play

The game prints the board before each turn and shows the active colour. Enter each move as two separate prompts:

```text
Enter move from : <row> <column>
Enter move to : <row> <column>
```

Both values must be integers from `0` through `7`.

Columns run left to right (`0`–`7`). Rows are entered from the perspective of the player whose turn it is:

| Player | Input row `0` is the | Input row `7` is the |
| --- | --- | --- |
| White | first/home rank | opponent's back rank |
| Black | first/home rank | opponent's back rank |

For example, White can move the pawn in column `4` forward one square with:

```text
Enter move from : 1 4
Enter move to : 2 4
```

Type `quit` at either prompt to exit the game.

## Board symbols

Pieces are shown using their symbols, while an empty square is displayed as `--`. The board is printed in its internal orientation, so use the turn-relative input coordinates above when entering moves.

## Current rules support

- Standard initial piece placement
- Alternating White and Black turns
- Legal movement validation for pawns, rooks, knights, bishops, queens, and kings
- Captures, including prevention of capturing a king
- Check notification after a move

## Limitations

This is a work in progress. Castling is not implemented, and the game currently does not finish automatically on checkmate, stalemate, promotion, or draw conditions.

## Project layout

```text
src/main/java/com/chess/
├── Main.java                 # CLI entry point and initial board setup
└── module/
    ├── board/                # Board and position models
    ├── game/                 # Game state and moves
    ├── piece/                # Piece types and colours
    └── rules/                # Movement and check validation
```
