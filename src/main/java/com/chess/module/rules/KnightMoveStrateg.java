package com.chess.module.rules;

import com.chess.module.board.Board;
import com.chess.module.board.Position;

public class KnightMoveStrateg implements MoveStrategy {

    @Override
    public boolean isValidMove(Board board, Position from, Position to) {
        int rowDiff = Math.abs(from.row()-to.row());
        int colDiff = Math.abs(from.col()-to.col());
        return (rowDiff == 2 && colDiff == 1) || (rowDiff == 1 && colDiff == 2);
    }
    
}
