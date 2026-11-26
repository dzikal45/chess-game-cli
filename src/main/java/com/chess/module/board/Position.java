package com.chess.module.board;

import com.chess.module.piece.Color;

public record Position(int row, int col) {
    public Position{
        if(row < 0 || row >= 8 || col<0 || col >= 8){
            throw new IllegalArgumentException("Invalid position");
        }
    }

    public static Position fromIndexColor(String row, String col, Color color){
            if(row == null || col == null || !row.matches("\\d+") || !col.matches("\\d+")){
                throw new IllegalArgumentException("Invalid input position");
            }
            boolean isWhite = Color.white == color;
            int startRow =  isWhite ? 7-Integer.valueOf(row) : Integer.valueOf(row);
            return new Position(startRow, Integer.valueOf(col));
    }


}
