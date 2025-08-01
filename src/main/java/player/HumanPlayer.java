package player;

import model.Mark;

import java.util.Scanner;
import java.util.logging.Logger;

public class HumanPlayer implements Player {
    private static final Scanner scanner = new Scanner(System.in);
    private static final Logger logger = Logger.getLogger(HumanPlayer.class.getName());

    /**
     * Prompts the user to enter a valid move and updates the board.
     *
     * @param board current game board array
     */
    @Override
    public void makeMove(char[] board) {
        boolean validMove = false;

        while (!validMove) {
            logger.info("Your move (1-9): ");
            String input = scanner.nextLine();

            if (input.matches("[1-9]")) {
                int move = Integer.parseInt(input) - 1;

                if (board[move] != Mark.PLAYER.getSymbol() && board[move] != Mark.AI.getSymbol()) {
                    board[move] = Mark.PLAYER.getSymbol();
                    validMove = true;
                } else {
                    logger.warning("That one is already in use. Enter another.");
                }
            } else {
                logger.warning("Invalid input. Please enter a number between 1 and 9.");
            }
        }
    }
}
