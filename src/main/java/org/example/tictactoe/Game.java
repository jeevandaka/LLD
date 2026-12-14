package org.example.tictactoe;

import java.util.List;
import java.util.Scanner;

public class Game {
    private final Board board;
    private final List<IPlayer> playerList;
    private GameStatus status = GameStatus.IN_PROCESS;
    private int turn = 0;
    private IPlayer winner;
    Scanner scanner = new Scanner(System.in);

    public Game(Board board, List<IPlayer> playerList) {
        this.board = board;
        this.playerList = playerList;
    }

    public GameStatus getStatus() {
        return status;
    }

    public IPlayer getWinner() {
        return winner;
    }

    public void play(){
        while(true){
            IPlayer p = playerList.get(turn);
            Position position = p.choosePosition(board,scanner);
            if(!board.isValidMove(position)){
                System.out.println("Please enter correct x and y ");
                continue;
            }
            board.place(position,p.getSymbol());

            if(board.isWinningMove(position,p.getSymbol())){
                status = GameStatus.WON;
                winner = p;
                return;
            }
            if(board.isFull()){
                status = GameStatus.DRAW;
                return;
            }
            turn = (turn+1)%2;
        }
    }
}
