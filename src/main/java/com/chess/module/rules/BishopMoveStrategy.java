package com.chess.module.rules;

import com.chess.module.board.Board;
import com.chess.module.board.Position;
import com.chess.module.piece.Piece;

public class BishopMoveStrategy implements MoveStrategy {

    @Override
    public boolean isValidMove(Board board, Position from, Position to) {

        int rowStep = Integer.compare(to.row(), from.row());
        int collStep = Integer.compare(to.col(), from.col());

        int rowDiff = Math.abs(from.row()-to.row());
        int colDiff = Math.abs(from.col()- to.col());

        if(to.row() == from.row() || to.col() == from.col()){
            return false;
        }
        if(rowDiff != colDiff){
            return false;
        }

        int row= from.row() + rowStep;
        int col= from.col() + collStep;

        while(row != to.row() && col != to.col()){
            if(!board.isEmpty(new Position(row, col))){
                return false;
            }

            row += rowStep;
            col += collStep;
        }

        return true;

    }
    
}
