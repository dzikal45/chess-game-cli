package com.chess.module.rules;

import com.chess.module.board.Board;
import com.chess.module.board.Position;

public interface MoveStrategy {
    boolean isValidMove(Board board, Position from, Position to);
}
