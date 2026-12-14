package org.example.tictactoe;

import java.util.Scanner;

public interface IPlayer {
    String getName();
    Symbol getSymbol();
    Position choosePosition(Board board, Scanner s);


}
