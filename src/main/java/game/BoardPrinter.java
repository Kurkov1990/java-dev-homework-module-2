package game;

import java.util.logging.Logger;

public class BoardPrinter {

    private static final Logger LOGGER = Logger.getLogger(BoardPrinter.class.getName());

    // Private constructor to prevent instantiation
    private BoardPrinter() {
        throw new UnsupportedOperationException("Utility class");
    }

    //Prints welcome message and user instructions.
    public static void printInstructions() {
        LOGGER.info("Enter box number to select. Enjoy!\n");
    }

    //Displays the current state of the game board.
    public static void printBoard(char[] board) {
        if (LOGGER.isLoggable(java.util.logging.Level.INFO)) {
            StringBuilder sb = new StringBuilder("\n");
            for (int i = 0; i < 9; i += 3) {
                sb.append(String.format(" %c | %c | %c %n", board[i], board[i + 1], board[i + 2]));
                if (i < 6) sb.append("---+---+---\n");
            }
            LOGGER.info(sb.toString());
        }
    }
}