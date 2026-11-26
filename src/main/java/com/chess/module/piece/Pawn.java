package com.chess.module.piece;

public class Pawn extends Piece {

    public  Pawn(Color color) {
        super(color);
    }

    @Override
    public String getSymbol() {
        return isWhite() ? "PW" : "pw";
    }
    
}
