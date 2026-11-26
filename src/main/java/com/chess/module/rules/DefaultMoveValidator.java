package com.chess.module.rules;


import com.chess.module.board.Board;
import com.chess.module.game.Move;
import com.chess.module.piece.Bishop;
import com.chess.module.piece.Color;
import com.chess.module.piece.King;
import com.chess.module.piece.Knight;
import com.chess.module.piece.Pawn;
import com.chess.module.piece.Piece;
import com.chess.module.piece.Queen;
import com.chess.module.piece.Rook;

public class DefaultMoveValidator {
    private MoveStrategy pawnMoveStrategy = new PawnMoveStrategy();
    private MoveStrategy rookMoveStrategy = new RookMoveStrategy();
    private MoveStrategy knighMoveStrategy = new KnightMoveStrateg();
    private MoveStrategy bishMoveStrategy = new BishopMoveStrategy();
    private MoveStrategy queenMoveStrategy = new QueenMoveStrategy();
    private MoveStrategy kingMoveStrategy = new KingMoveStrategy();

    public boolean isValid(Board board, Move move, Color currentTurn) {
        Piece piece = board.getPiece(move.from());
        if(piece == null){
            throw new IllegalArgumentException("There is no piece in that position");
        }
        if(piece.getColor() != currentTurn){
            throw new IllegalArgumentException("Invalid move current turn is "+ currentTurn);
        }
        
        Piece target = board.getPiece(move.to());
        if(target != null){
            if(target.getColor() == currentTurn){
                return false;
            }

            if(target instanceof King){
                throw new IllegalArgumentException("King cannot be capture");
            }
        }

        return getStrategy(piece).isValidMove(board, move.from(), move.to());

    }

    public MoveStrategy getStrategy(Piece piece){
        if(piece instanceof Pawn){
            return pawnMoveStrategy;
        }
        if(piece instanceof Rook){
            return rookMoveStrategy;
        }
        if(piece instanceof Knight){
            return knighMoveStrategy;
        }
        if(piece instanceof Bishop){
            return bishMoveStrategy;
        }
        if(piece instanceof Queen){
            return queenMoveStrategy;
        }
        if(piece instanceof King){
            return kingMoveStrategy;
        }
        throw new IllegalArgumentException("Unknow piece");
    } 
}
