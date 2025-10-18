import java.util.*;
class main{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        boolean playAgain=true;
        System.out.println("Welcome to Tic-Tac-Toe!");
        System.out.println("Players take turns marking a cell in a grid.");
        System.out.println("The first player to get n marks in a row (horizontally, vertically, or diagonally) wins.");
        System.out.println("To make a move, enter the row and column numbers (0-indexed) separated by a space.");
        while(playAgain){
            System.out.println("Enter the size of the Tic-Tac-Toe board (3 for 3x3): ");
            int n=sc.nextInt();
            System.out.println("Enter Player 1 name (X): ");
            String player1 = sc.next();
            System.out.println("Enter Player 2 name (O): ");   
            String player2 = sc.next();
            char[][] board = new char[n][n];
            for(int i=0;i<n;i++){
                for(int j=0;j<n;j++){
                    board[i][j] = ' ';
                }
            }
            char player = 'X';
            boolean gameOver = false;
            int m=0;
            while(!gameOver){
                System.out.println("Current board:");
                printBoard(board);
                if(player == 'X'){
                    System.out.println(player1 + "'s turn to play ");
                } else{
                    System.out.println(player2 + "'s turn to play ");
                }
                int row = sc.nextInt();
                int col = sc.nextInt(); 
                if(row < 0 || row > n-1 || col < 0 || col > n-1){
                    System.out.println("Invalid move. Try again.");
                    continue;
                }
                if(board[row][col] == ' '){
                    board[row][col] = player;
                    m++;
                    gameOver = checkWin(board, player);
                    if(gameOver){
                        printBoard(board);
                        if(player == 'X'){
                            System.out.println(player1 + " wins!");
                        } else{
                            System.out.println(player2 + " wins!");
                        }
                        gameOver = true;
                    } else if(m == 9){
                        System.out.println("It's a draw!");
                        gameOver = true;
                    } else {
                        player = (player == 'X') ? 'O' : 'X';
                    }
                } else{
                    System.out.println("Cell already occupied. Try again.");
                }
            }
            System.out.println("Do you want to play again? (y/n):");
            char response = sc.next().toLowerCase().charAt(0);
            if(response != 'y'){
                playAgain = false;
            }
        }
    }
    public static void printBoard(char[][] board){
        int n = board.length;
        System.out.print(" ");
        for(int j=0;j<n;j++){
            System.out.print(j+"    ");
        }
        System.out.println();
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                System.out.print("+---");
            }
            System.out.println("+");
            for(int j=0;j<n;j++){
                System.out.print(" | " + board[i][j]);
            }
            System.out.println(" | ");
        }
    }
    public static boolean checkWin(char[][] board, char player){
        int n= board.length;
        for(int i=0;i<n;i++){
            boolean rowWin=true;
            boolean colWin=true;
            for(int j=0;j<n;j++){
                if(board[i][j] != player){
                    rowWin=false;
                }
                if(board[j][i] != player){
                    colWin=false;
                }
            }
            if(rowWin || colWin){
                return true;
            }
        }
        boolean diag1=true;
        boolean diag2=true;
        for(int i=0;i<n;i++){
            if(board[i][i] != player){
                diag1=false;
            }
            if(board[i][n-i-1] != player){
                diag2=false;
            }
        }
        return diag1 || diag2;
    }
}