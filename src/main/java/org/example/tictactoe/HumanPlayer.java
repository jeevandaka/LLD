package org.example.tictactoe;

import java.util.Scanner;

public class HumanPlayer implements IPlayer{
    private final String name;
    private final Symbol symbol;

    public HumanPlayer(String name, Symbol symbol) {
        this.name = name;
        this.symbol = symbol;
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
    public Position choosePosition(Board board , Scanner s) {
        int x,y;
        System.out.println("Player " + name + " , Please Choose the Position On the Grid \n");
        board.printBoard();

        System.out.println("Choose Coordinate x : ");
        x = s.nextInt();
        System.out.println("Choose Coordinate y : ");
        y = s.nextInt();

        return new Position(x,y);
    }
}
