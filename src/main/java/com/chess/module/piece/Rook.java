package com.chess.module.piece;

public class Rook extends Piece{
    public Rook(Color color) {
        super(color);
    }

    public String getSymbol(){
        return isWhite() ? "RK" : "rk";
    }
    
}
