package com.chess.module.board;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

import com.chess.module.piece.Color;
import com.chess.module.piece.Piece;

public class Board{
    private final Piece[][] chessboard;
    private Position whiteKingPosition;
    private Position blackKingPosition;
    private Set<Position> whitePiecePositions = new HashSet<>();
    private Set<Position> blackPiecePositions = new HashSet<>();

    public Board(){
        this.chessboard = new Piece[8][8];
        this.whiteKingPosition = new Position(7, 4);
        this.blackKingPosition = new Position(0, 4);

    }

    public Piece getPiece(Position position){
        return chessboard[position.row()][position.col()];
    }

    public void setPiece(Position position, Piece piece){
        Piece exisiting = getPiece(position);
        if(exisiting != null){
            getPiecePositions(exisiting.getColor()).remove(position);
        }
        chessboard[position.row()][position.col()] = piece;
        if(piece != null){
            getPiecePositions(piece.getColor()).add(position);
        }
    }

    public boolean isEmpty(Position position){
        return chessboard[position.row()][position.col()] == null;
    }

    public void movePiece(Position from, Position to){
        Piece piece = getPiece(from);
        if(piece == null){
            throw new IllegalArgumentException("No piece from given position");
        }
        setPiece(to,piece);
        setPiece(from, null);
    }

    public void printBoard(){
        System.out.println("0  1  2  3  4  5  6  7");
        for(int i = 0; i<8; i++){
            for(int j=0; j<8; j++){
              Piece piece = chessboard[i][j];
              System.out.print(piece == null ? "-- " : piece.getSymbol() + " ");
            }
            System.out.println("");
        }
        System.out.println("0  1  2  3  4  5  6  7");
    }

    public void setKingPosition(Position position, Color color){
        if(Color.white == color){
            whiteKingPosition = position;
            return;
        }
        blackKingPosition = position;
    }
    public Position getKingPosition(Color color){
        return Color.white == color ? whiteKingPosition : blackKingPosition;
    }
    public Set<Position> getPiecePositions(Color color){
        return Color.white == color ? whitePiecePositions : blackPiecePositions;
    }

    public Board copy(){
        Board copiedBoard = new Board();

        for (Position position : getPiecePositions(Color.white)) {
            copiedBoard.setPiece(position, getPiece(position));
        }

        for (Position position : getPiecePositions(Color.black)) {
            copiedBoard.setPiece(position, getPiece(position));
        }

        return copiedBoard;
    }


}