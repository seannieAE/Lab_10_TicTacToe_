import java.util.Scanner;
public class TicTacToe {
    private static final int ROWS = 3;
    private static final int COLS = 3;
    private static String board [][] = new String[ROWS][COLS];

    public static void main(String[] args) {
        clearBoard();
        Scanner in= new Scanner(System.in);
        int row,col;
        String rowPrompt,colPrompt;
        boolean done=false;
        String currentPlayer=" ";

        do{
            while(true) {
                rowPrompt = "Player " + currentPlayer + "enter row move";
                colPrompt = "Player " + currentPlayer + "enter col move";
                row = SafeInput.getRangedInt(in, rowPrompt, 1, 3) - 1;
                col = SafeInput.getRangedInt(in, colPrompt, 1, 3) - 1;
                if (isValidMove(row, col)) {
                    board[row][col] = currentPlayer;
                    break;
                } else {
                    System.out.println("Enter a valid move");
                }
            }

            //if(isWin(currentPlayer)){
            // done=true;
            //}

        }while(!done);

    }
    private static void clearBoard(){//sets all the board elements to a space
        for(int row=0;row<ROWS; row++){
            for(int col=0;col<COLS;col++){
                board[row][col]=" ";
            }
        }

    }
    private static void display(){//shows the Tic Tac Toe game used as part of the prompt for the users move choice...
        for (int row=0;row<ROWS;row++){
            for (int col=0;col<COLS;col++){
                System.out.print(board[row][col]);
                if(col<2){
                    System.out.print("|");
                }
            }
            //move to a new line after each row
            System.out.println();
            if(row<2){
                System.out.println("-----");
            }
        }


    }
    private static boolean isValidMove(int row, int col){//returns true if there is a space at the given proposed move coordinates which means it is a legal move.
        if(board[row][col].equals(" ")){
            return true;
        }
        return false;


    }
    private static boolean isWin(String player){//checks to see if there is a win state on the current board for the specified player (X or O) This method in turn calls three additional methods that break down the 3 kinds of wins that are possible.
        int X=0;
        int O=0;

        if (X==3){
           System.out.println("This is a win");
        }else if (O==3){
            System.out.println("This is a win");
        }
        return true;
    }
    private static boolean isColWin(String player){// checks for a col win for specified player
        if (COLS==3){
            System.out.println("This is a col win");
        }
        return true;
    }
    private static boolean isRowWin(String player) {// checks for a row win for the specified player
        if (ROWS==3){
            System.out.println("This is a row win");
        }
        return true;
    }
    private static boolean isDiagonalWin(String player){// checks for a diagonal win for the specified player
        if (ROWS + COLS ==3){
            System.out.println("This is a diagonal win");
        }
        return true;
    }
    private static boolean isTie(){// checks for a tie condition: all spaces on the board are filled OR there is an X and an O in every win vector (i.e. all possible 8 wins are blocked by having both and X and an O in them.)
        if (ROWS + COLS !=3){
            System.out.println("This is a tie");
        }
        return true;

    }
}