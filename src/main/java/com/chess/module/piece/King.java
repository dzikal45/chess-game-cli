package com.chess.module.piece;

public class King extends Piece {
    public King(Color color){
        super(color);
    }

    public String getSymbol(){
        return isWhite() ? "KI" : "ki";
    }
    
}
