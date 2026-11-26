package com.chess.module.piece;

public class Knight extends Piece {

    public Knight(Color color) {
        super(color);
        //TODO Auto-generated constructor stub
    }

    @Override
    public String getSymbol() {
        return isWhite() ? "KN" : "kn";
    }
    
}
