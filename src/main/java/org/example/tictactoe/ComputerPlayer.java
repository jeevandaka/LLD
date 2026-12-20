package org.example.tictactoe;

public record ComputerPlayer(Symbol symbol) implements IPlayer {

    @Override
    public String getName() {
        return "Computer";
    }

    @Override
    public Position choosePosition(Board board) {
        int x = -1, y = -1;
        for (int i = 0; i < board.getN(); i++) {
            for (int j = 0; j < board.getN(); j++) {
                if (board.isPositionAvailable(i, j)) {
                    return new Position(i, j);
                }
            }
        }
        return new Position(x, y);
    }
}
