package com.chess.module.rules;

import com.chess.module.board.Board;
import com.chess.module.board.Position;
import com.chess.module.piece.Color;
import com.chess.module.piece.Pawn;
import com.chess.module.piece.Piece;

public class PawnMoveStrategy implements MoveStrategy {

    @Override
    public boolean isValidMove(Board board, Position from, Position to) {
        Piece pawnPiece = board.getPiece(from);
        int direction = pawnPiece.isWhite() ? -1 : 1;
        int startRow = pawnPiece.isWhite() ? 6 : 1;
        int rowDiff = to.row() - from.row();
        int colDiff = Math.abs(to.col() - from.col());

        Piece target = board.getPiece(to);

        //move one forward
        if(colDiff == 0 && rowDiff == direction){
            return target == null;
        }

        //move two squares
        if(colDiff == 0 && rowDiff == (2*direction) && startRow == from.row() ){
            Position middle = new Position(from.row() + direction, from.col());
            return board.isEmpty(middle) && target == null;
        }

        // capture diagonal
        if(colDiff == 1 && rowDiff == direction ){
            return target != null && target.getColor() != pawnPiece.getColor();
        }

        return false;
    }
    
}
