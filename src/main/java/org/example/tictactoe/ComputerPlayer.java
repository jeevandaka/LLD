package org.example.tictactoe;

public class ComputerPlayer implements IPlayer{
    private final Symbol symbol;

    public ComputerPlayer(Symbol symbol) {
        this.symbol = symbol;
    }

    @Override
    public String getName() {
        return "Computer";
    }

    @Override
    public Symbol getSymbol() {
        return symbol;
    }

    @Override
    public Position choosePosition(Board board) {
        int x=-1,y=-1;
        for(int i = 0; i<board.getN(); i++){
            for(int j = 0; j<board.getN(); j++){
                if(board.getGrid()[i][j] == null){
                    return new Position(i,j);
                }
            }
        }
        return new Position(x,y);
    }
}
