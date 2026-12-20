package org.example.tictactoe;

import java.util.Scanner;

public interface IPlayer {
    String getName();
    Symbol symbol();
    Position choosePosition(Board board);


}
