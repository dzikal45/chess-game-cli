package com.chess.module.rules;

import java.util.Set;

import com.chess.module.board.Board;
import com.chess.module.board.Position;
import com.chess.module.piece.Color;
import com.chess.module.piece.King;
import com.chess.module.piece.Piece;

public class CheckDetector {
    private final DefaultMoveValidator defaultMoveValidator = new DefaultMoveValidator();
    
    public boolean isInCheck(Board board, Color color){
        Position kingPosition = board.getKingPosition(color);
        Color enemy = Color.white == color ? Color.black : Color.white;
        Set<Position>  piecePosition = board.getPiecePositions(enemy);
        for(Position ps : piecePosition){
            if(canAttack(board, ps, kingPosition)){
                return true;
            }
        }
        return false;
    }

    private boolean canAttack(Board board, Position fromPosition, Position kingPosition){
            Piece piece = board.getPiece(fromPosition);
            MoveStrategy moveStrategy = defaultMoveValidator.getStrategy(piece);
            return moveStrategy.isValidMove(board, fromPosition, kingPosition);

    }
}
