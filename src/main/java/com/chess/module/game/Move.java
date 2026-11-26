package com.chess.module.game;

import com.chess.module.board.Position;
import com.chess.module.piece.Color;

public record Move(Position from, Position to) {
    public Move{
        if(from == null || to == null){
            throw new IllegalArgumentException("Move cannot be null");
        }

        if(from.equals(to)){
            throw new IllegalArgumentException("Move from and to cannot be same");
        }
    }

    public static Move fromInput(String input1, String input2, Color color){
        String[] parts = input1.trim().split("\\s+");
        String[] parts2 = input2.trim().split("\\s+");

        if(parts.length != 2 && parts2.length != 2){
            throw new IllegalArgumentException("Invalid input");
        }
        return new Move(Position.fromIndexColor(parts[0], parts[1], color), Position.fromIndexColor(parts2[0], parts2[1], color));
    }

    //TODO implement Castling
    
} 
