package com.chess.module.rules;

import com.chess.module.board.Board;
import com.chess.module.board.Position;
import com.chess.module.piece.Color;
import com.chess.module.piece.Piece;

public class CheckMateDetector {
    private final CheckDetector checkDetector;
    private final DefaultMoveValidator defaultMoveValidator;

    public CheckMateDetector(){
        this.checkDetector = new CheckDetector();
        this.defaultMoveValidator = new DefaultMoveValidator();
    }

    public boolean isCheckMate(Board board, Color color){
        if(!checkDetector.isInCheck(board, color)){
            return false;
        }

        return !hasLegalMove(board, color);
    }

    public boolean hasLegalMove(Board board, Color color){
        // for(Position from : board.getPiecePositions(color)){
            
        // }
        //TODO implement legalMove
        return false;
    }
}
