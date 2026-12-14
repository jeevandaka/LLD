package org.example.tictactoe;

import java.util.Arrays;

public class Board {
    private Symbol[][] grid = null;
    int n;
    int noOfSymbolFilled = 0;

    public Board(int n) {
        this.n = n;
        grid = new Symbol[n][n];
        for(int i=0;i<n;i++){
            Arrays.fill(grid[i], Symbol.N);
        }
    }

    public void printBoard(){
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                System.out.print(grid[i][j]);
            }
            System.out.println();
        }
    }

    boolean isValidMove(Position p){
        if(p.x >= n || p.x < 0) return false;
        if(p.y >= n || p.y < 0) return false;

        return grid[p.x][p.y] == Symbol.N;
    }

    void place(Position p, Symbol s){
        grid[p.x][p.y] = s;
        noOfSymbolFilled++;
    }

    boolean isWinningMove(Position p, Symbol s){
        int row = p.getX();
        int col = p.getY();
        boolean rowMatch = true, colMatch = true, leftDigoMatch = true, rightDigoMatch = true;

        for(int i=0;i<n;i++){
            if (grid[row][i] != s) {
                rowMatch = false;
                break;
            }
        }
        for(int i=0;i<n;i++){
            if (grid[i][col] != s) {
                colMatch = false;
                break;
            }
        }
        for(int i=0;i<n;i++){
            if (grid[i][i] != s) {
                leftDigoMatch = false;
                break;
            }
        }
        for(int i=0;i<n;i++){
            if (grid[i][n-1-i] != s) {
                rightDigoMatch = false;
                break;
            }
        }

        System.out.println(rowMatch + " " + colMatch + " " + leftDigoMatch + " " + rightDigoMatch);

        return rowMatch || colMatch || leftDigoMatch || rightDigoMatch;
    }

    boolean isFull(){
        return noOfSymbolFilled == n*n;
    }

}
