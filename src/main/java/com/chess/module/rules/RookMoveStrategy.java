package com.chess.module.rules;

import com.chess.module.board.Board;
import com.chess.module.board.Position;
import com.chess.module.piece.Piece;

public class RookMoveStrategy implements MoveStrategy {

    @Override
    public boolean isValidMove(Board board, Position from, Position to) {

        if(from.row() != to.row() && from.col() != to.col()){
            return false;
        }

        int rowStep = Integer.compare(to.row(), from.row());
        int colStep = Integer.compare(to.col(), from.col());

        int row = from.row() + rowStep;
        int col = from.col() + colStep;
        // Check each square between the rook and its destination. The
        // destination itself is checked by DefaultMoveValidator, which allows
        // an opponent piece to be captured.
        while(row != to.row() || col != to.col()){
            if(!board.isEmpty(new Position(row, col))){
                return false;
            }
            row += rowStep;
            col += colStep;
        }
        return true;

    }
    
}
