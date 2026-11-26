package com.chess.module.piece;

public abstract class Piece {
    private final Color color;
    protected Piece(Color color){
        this.color = color;
    }

    public Color getColor(){
        return this.color;
    }

    public boolean isWhite(){
        return Color.white == getColor();
    }

    public abstract String getSymbol();
}
