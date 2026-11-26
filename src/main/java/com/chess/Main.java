package com.chess;

import java.util.Scanner;

import com.chess.module.board.Board;
import com.chess.module.board.Position;
import com.chess.module.game.ChessGame;
import com.chess.module.game.GameState;
import com.chess.module.game.Move;
import com.chess.module.piece.Bishop;
import com.chess.module.piece.Color;
import com.chess.module.piece.King;
import com.chess.module.piece.Knight;
import com.chess.module.piece.Pawn;
import com.chess.module.piece.Queen;
import com.chess.module.piece.Rook;

public class Main{
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        ChessGame chessGame = new ChessGame();
        Board board = chessGame.getCurrentBoard();

        Position a8 = Position.fromIndexColor("0", "0", Color.black);
        board.setPiece(a8, new Rook(Color.black));
        Position b8 = Position.fromIndexColor("0", "1", Color.black);
        board.setPiece(b8, new Knight(Color.black));
        Position c8 = Position.fromIndexColor("0", "2", Color.black);
        board.setPiece(c8, new Bishop(Color.black));
        Position d8 = Position.fromIndexColor("0", "3", Color.black);
        board.setPiece(d8, new Queen(Color.black));
        Position e8 = Position.fromIndexColor("0", "4", Color.black);
        board.setPiece(e8, new King(Color.black));
        Position f8 = Position.fromIndexColor("0", "5", Color.black);
        board.setPiece(f8, new Bishop(Color.black));
        Position g8 = Position.fromIndexColor("0", "6", Color.black);
        board.setPiece(g8, new Knight(Color.black));
        Position h8 = Position.fromIndexColor("0", "7", Color.black);
        board.setPiece(h8, new Rook(Color.black));

        Position a7 = Position.fromIndexColor("1", "0", Color.black);
        board.setPiece(a7, new Pawn(Color.black));
        Position b7 = Position.fromIndexColor("1", "1", Color.black);
        board.setPiece(b7, new Pawn(Color.black));
        Position c7 = Position.fromIndexColor("1", "2", Color.black);
        board.setPiece(c7, new Pawn(Color.black));
        Position d7 = Position.fromIndexColor("1", "3", Color.black);
        board.setPiece(d7, new Pawn(Color.black));
        Position e7 = Position.fromIndexColor("1", "4", Color.black);
        board.setPiece(e7, new Pawn(Color.black));
        Position f7 = Position.fromIndexColor("1", "5", Color.black);
        board.setPiece(f7, new Pawn(Color.black));
        Position g7 = Position.fromIndexColor("1", "6", Color.black);
        board.setPiece(g7, new Pawn(Color.black));
        Position h7 = Position.fromIndexColor("1", "7", Color.black);
        board.setPiece(h7, new Pawn(Color.black));

        Position a1 = Position.fromIndexColor("0", "0", Color.white);
        board.setPiece(a1, new Rook(Color.white));
        Position b1 = Position.fromIndexColor("0", "1", Color.white);
        board.setPiece(b1, new Knight(Color.white));
        Position c1 = Position.fromIndexColor("0", "2", Color.white);
        board.setPiece(c1, new Bishop(Color.white));
        Position d1 = Position.fromIndexColor("0", "3", Color.white);
        board.setPiece(d1, new Queen(Color.white));
        Position e1 = Position.fromIndexColor("0", "4", Color.white);
        board.setPiece(e1, new King(Color.white));
        Position f1 = Position.fromIndexColor("0", "5", Color.white);
        board.setPiece(f1, new Bishop(Color.white));
        Position g1 = Position.fromIndexColor("0", "6", Color.white);
        board.setPiece(g1, new Knight(Color.white));
        Position h1 = Position.fromIndexColor("0", "7", Color.white);
        board.setPiece(h1, new Rook(Color.white));

        Position a2 = Position.fromIndexColor("1", "0", Color.white);
        board.setPiece(a2, new Pawn(Color.white));
        Position b2 = Position.fromIndexColor("1", "1", Color.white);
        board.setPiece(b2, new Pawn(Color.white));
        Position c2 = Position.fromIndexColor("1", "2", Color.white);
        board.setPiece(c2, new Pawn(Color.white));
        Position d2 = Position.fromIndexColor("1", "3", Color.white);
        board.setPiece(d2, new Pawn(Color.white));
        Position e2 = Position.fromIndexColor("1", "4", Color.white);
        board.setPiece(e2, new Pawn(Color.white));
        Position f2 = Position.fromIndexColor("1", "5", Color.white);
        board.setPiece(f2, new Pawn(Color.white));
        Position g2 = Position.fromIndexColor("1", "6", Color.white);
        board.setPiece(g2, new Pawn(Color.white));
        Position h2 = Position.fromIndexColor("1", "7", Color.white);
        board.setPiece(h2, new Pawn(Color.white));


        chessGame.start();
        while(chessGame.getCurrentState() == GameState.IN_PROGRESS){
            chessGame.getCurrentBoard().printBoard();
            System.out.println("Current turn is "+ chessGame.getCurrentTurn());
            System.out.print("Enter move from : ");
            String fromInput = in.nextLine();
            if ("quit".equalsIgnoreCase(fromInput.trim())) {
                break;
            }
            System.out.println("");
            System.out.print("Enter move to : ");
            String toInput = in.nextLine();
            if ("quit".equalsIgnoreCase(toInput.trim())) {
                break;
            }

            try{
                Move move = Move.fromInput(fromInput, toInput, chessGame.getCurrentTurn());
                System.out.println("Before move");
                chessGame.getCurrentBoard().printBoard();
                System.out.println();
                if(chessGame.makeMove(move)){
                    System.out.println("Success make move");
                }else{
                    System.out.println("failed make move");
                }

            }catch(IllegalArgumentException ex){
                System.out.println(ex.getMessage());
            }
            
        }
        in.close();
    }
}
