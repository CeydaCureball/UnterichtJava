package U017_2DArrays;

import Nachhilfe.string_klasse.StringConcat;

public class KinoSaal {


    public static void main(String[] args){
        char[][] board = new char[5][10];
        saalErstellen(board);
    }

    public static void saalErstellen(char[][] board){
        for(int row = 0; row < board.length; row++){
            for(int col = 0; col < board[0].length; col++){
                board[row][col] = '0';
            }
        }
    }

    public static void saalAusgeben(char[][] board){

        for(int row = 0; row < board.length; row++){
            for(int col = 0; col < board[0].length; col++){
                System.out.print(board[row][col] +" ");
            }
            System.out.println();
        }

    }

}
