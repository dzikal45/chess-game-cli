package com.chess.module.game;

import com.chess.module.board.Board;
import com.chess.module.board.Position;
import com.chess.module.piece.Color;
import com.chess.module.piece.King;
import com.chess.module.piece.Piece;
import com.chess.module.rules.CheckDetector;
import com.chess.module.rules.DefaultMoveValidator;

public class ChessGame {
    private final Board board;
    private Color currentTurn;
    private GameState gameState;
    private DefaultMoveValidator defaultMoveValidator;
    private CheckDetector checkDetector;

    public ChessGame(){
        this.board = new Board();
        this.currentTurn = Color.white;
        this.gameState = GameState.NOT_STARTED;
        this.defaultMoveValidator = new DefaultMoveValidator();
        this.checkDetector = new CheckDetector();
    }

    public void start(){
        if(GameState.NOT_STARTED != gameState){
            throw new IllegalArgumentException("game already started");
        }
        gameState = GameState.IN_PROGRESS;
    }

    public boolean makeMove(Move move){
        if(gameState != GameState.IN_PROGRESS){
            throw new IllegalArgumentException("Game is not running");
        }
        
        Piece piece = board.getPiece(move.from());
        if(piece == null){
            throw new IllegalArgumentException("No piece from given position");
        }

        if(piece.getColor() != currentTurn){
            throw new IllegalArgumentException("Invalid move piece current move is "+ currentTurn.name());
        }

        Piece target = board.getPiece(move.to());
        if(target != null && target.getColor() == currentTurn){
            System.out.println("Invalid move there is already piece in that position");
            return false;
        }

        if(!defaultMoveValidator.isValid(board, move, currentTurn)){
            return false;
        }
        //simulate move
        Board simulatedBoard = board.copy();

        simulatedBoard.movePiece(move.from(), move.to());
        if(checkDetector.isInCheck(board, currentTurn)){
            return false;
        }
        
        board.movePiece(move.from(), move.to());
        if(piece instanceof King){
            board.setKingPosition(new Position(move.to().row(), move.to().col()), currentTurn);
        }
        switchTurn();
        if(checkDetector.isInCheck(board, currentTurn)){
           System.out.println("CHECK!!!");
        }
        return true;
    }

    public void switchTurn(){
        currentTurn = currentTurn == Color.white ? Color.black : Color.white;
    }

    public Board getCurrentBoard(){
        return this.board;
    }
    public Color getCurrentTurn(){
        return this.currentTurn;
    }
    public GameState getCurrentState(){
        return this.gameState;
    }
}
