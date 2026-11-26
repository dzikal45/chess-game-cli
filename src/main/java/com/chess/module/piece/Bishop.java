package com.chess.module.piece;

public class Bishop extends Piece {

    public Bishop(Color color) {
        super(color);
        //TODO Auto-generated constructor stub
    }

    @Override
    public String getSymbol() {
        return isWhite() ? "BS" : "bs";
    }
    
}
