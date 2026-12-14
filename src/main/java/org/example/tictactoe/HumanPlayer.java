package org.example.tictactoe;

import java.util.Scanner;

public class HumanPlayer implements IPlayer{
    private final String name;
    private final Symbol symbol;
    private final Scanner s;

    public HumanPlayer(String name, Symbol symbol, Scanner s) {
        this.name = name;
        this.symbol = symbol;
        this.s = s;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public Symbol getSymbol() {
        return symbol;
    }

    @Override
    public Position choosePosition(Board board) {
        int x=0,y=0;
        System.out.println("Player " + name + " , Please Choose the Position On the Grid \n");
        board.printBoard();

        System.out.println("Choose Coordinate x : ");
        try{
            x = s.nextInt();
        }catch (Exception ignored){
            System.out.println("Wrong input type please select numbers");
            choosePosition(board);
        }
        System.out.println("Choose Coordinate y : ");
        try {
            y = s.nextInt();
        }catch (Exception ignored){
            System.out.println("Wrong input type please select numbers");
            choosePosition(board);
        }

        return new Position(x,y);
    }
}
