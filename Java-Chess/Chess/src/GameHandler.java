import Constructors.Move;
import Constructors.Pawn;

import java.util.Scanner;


public class GameHandler {
    public static void main(String[] args) {
        char[][] CHESSBOARD = new char[8][8];
        createBoard(CHESSBOARD);

        //get moves from the user
        movePiece(CHESSBOARD, makeMove(CHESSBOARD));
        printBoard(CHESSBOARD);
    }
    //change this later to get the specific piece and move it accordingly, this is a draft
    private static void movePiece(char[][] CHESSBOARD,Move move){
        //convert user input into coordinates for easier navigation
        int destinationColumnNum = move.getDestinationColumn() - 'A';
        int startingColumnNum = move.getStartingColumn() - 'A';

         //get the piece type
        switch(move.getPiece()){
            case 'P':
                //if pawn check pawn valid moves
                Pawn pawn = new Pawn(move.getStartingRow() - 1, startingColumnNum);
                if(pawn.isValidPawnMove(move)){
                    System.out.println("move is valid"); // di na reach

                    //plan is extract natin to to another method and get if its taking or moving tas i case switch nalang
                    if(CHESSBOARD[move.getDestinationRow() - 1][destinationColumnNum] == '-'){ //first check if tile is unoccupied, di pa na check check if take lmao
                        CHESSBOARD[move.getStartingRow() - 1][startingColumnNum] = '-'; //delete cell
                        CHESSBOARD[move.getDestinationRow() - 1][destinationColumnNum] = 'P'; //place the piece
                    }
                }
                System.out.println("case completed");
                break;
            case 'R':
                break;
            case 'k':
                break;
            case 'B':
                break;
            case 'K':
                break;
            case 'Q':
                break;
        }


    }

    private static Move makeMove(char[][] CHESSBOARD){
        Scanner scan = new Scanner(System.in);
        System.out.println("Make a move");
        printBoard(CHESSBOARD);

        System.out.println("Choose piece to move (letter only)");
        char piece = scan.next().charAt(0);

        System.out.println("enter piece coordinates (row[space]col)");
        int startingRow = scan.nextInt();
        char startingColumn = scan.next().charAt(0);

        System.out.println("enter move coordinates (row[space]col)");
        int destinationRow = scan.nextInt();
        char destinationColumn = scan.next().charAt(0);

        return new Move(piece,destinationColumn,destinationRow,startingColumn,startingRow);
    }

    private static void createBoard(char[][] CHESSBOARD) {
        for(int i = 0; i < 8 ; i++)
            for(int j = 0; j < 8; j++) {
                if(i == 1 || i == 6) {
                    CHESSBOARD[i][j] = 'P';
                }
                    else if(i == 0 || i ==7){
                        switch (j){
                            case 0, 7:
                                CHESSBOARD[i][j] ='R';
                                break;
                            case 1,6:
                                CHESSBOARD[i][j] = 'k';
                                break;
                            case 2,5:
                                CHESSBOARD[i][j] = 'B';
                                break;
                            case 3:
                                CHESSBOARD[i][j] = 'K';
                                break;
                            case 4:
                                CHESSBOARD[i][j] = 'Q';
                                break;
                        }
                    } else {
                        CHESSBOARD[i][j] = '-';
                }
            }
    }



    private static void printBoard(char[][] CHESSBOARD) {
        for (int j =0; j < 8; j ++){
            System.out.print((char) ('A' + j) + " ");
            }


        System.out.println();
        for(int i =0; i < 8; i++) {
            for (int j = 0; j < 8; j++) {
                System.out.print(CHESSBOARD[i][j] + " ");
                if (j == 7) {
                    System.out.print(i + 1);
                    System.out.println();
                }
            }
        }
    }
}
