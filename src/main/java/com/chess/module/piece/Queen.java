package com.chess.module.piece;

public class Queen extends Piece {
    public Queen(Color color){
        super(color);
    }

    public String getSymbol(){
        return isWhite() ? "QU" : "qu";
    }
    
}
