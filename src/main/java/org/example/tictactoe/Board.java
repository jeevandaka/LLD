package org.example.tictactoe;

import java.util.Arrays;

public class Board {
    private Symbol[][] grid = null;
    private final int n;
    private int noOfSymbolFilled = 0;

    public Board(int n) {
        this.n = n;
        grid = new Symbol[n][n];
    }

    public int getN() {
        return n;
    }

    public void printBoard(){
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                if(grid[i][j] == null){
                    System.out.print("- ");
                }
                else{
                    System.out.print(grid[i][j] + " ");
                }
            }
            System.out.println();
        }
    }

    boolean isValidMove(Position p){
        if(p.getX() >= n || p.getX() < 0) return false;
        if(p.getY() >= n || p.getY() < 0) return false;

        return grid[p.getX()][p.getY()] == null;
    }

    void place(Position p, Symbol s){
        grid[p.getX()][p.getY()] = s;
        noOfSymbolFilled++;
    }

    boolean isPositionAvailable(int i, int j){
        return grid[i][j] == null;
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
