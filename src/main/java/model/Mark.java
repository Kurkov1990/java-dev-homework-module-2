package model;

/**
 * Enum representing a player's mark (X or O) on the board.
 */
public enum Mark {
    PLAYER('X'), AI('O');

    private final char symbol;

    Mark(char symbol) {
        this.symbol = symbol;
    }

    public char getSymbol() {
        return symbol;
    }
}
