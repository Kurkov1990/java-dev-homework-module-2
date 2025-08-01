package game;

import model.Mark;
import player.AiPlayer;
import player.HumanPlayer;
import player.Player;

import java.util.logging.Logger;

/**
 * The main game class that manages the game logic (including the game loop,
 * board state, player moves, win conditions, etc.)
 */
public class TicTacToeGame {
    private static final Logger logger = Logger.getLogger(TicTacToeGame.class.getName());
    private final char[] board = new char[9];
    private final Player human = new HumanPlayer();
    private final Player ai = new AiPlayer();

    //Main game loop method
    public void play() {
        initializeBoard();
        BoardPrinter.printInstructions();

        boolean gameEnded = false;

        while (!gameEnded) {
            BoardPrinter.printBoard(board);

            gameEnded = playerTurn(human, Mark.PLAYER);
            if (!gameEnded) {
                gameEnded = playerTurn(ai, Mark.AI);
            }
        }
    }
    /**
     * Executes a player's turn and checks for game end conditions.
     *
     * @param player the player (human or AI) making the move
     * @param mark   the mark (X or O) of the player
     * @return true if the game ended after this turn, false otherwise
     */
    private boolean playerTurn(Player player, Mark mark) {
        player.makeMove(board);

        if (checkWin(mark.getSymbol())) {
            BoardPrinter.printBoard(board);
            if (mark == Mark.PLAYER) {
                logger.info("You won the game!\nCreated by Shreyas Saha. Thanks for playing!");
            } else {
                logger.info("You lost the game!\nCreated by Shreyas Saha. Thanks for playing!");
            }
            return true;
        }

        if (isBoardFull()) {
            BoardPrinter.printBoard(board);
            logger.info("It's a draw!\nCreated by Shreyas Saha. Thanks for playing!");
            return true;
        }

        return false;
    }

    /**
     * Initializes the game board with values '1' to '9'.
     */
    private void initializeBoard() {
        for (int i = 0; i < 9; i++) {
            board[i] = (char) ('1' + i);
        }
    }

    /**
     * Checks if the given mark (X or O) has a winning combination.
     *
     * @param mark character to check for a win (X or O)
     * @return true if the mark has won, false otherwise
     */
    private boolean checkWin(char mark) {
        int[][] winPatterns = {
                {0, 1, 2}, {3, 4, 5}, {6, 7, 8},
                {0, 3, 6}, {1, 4, 7}, {2, 5, 8},
                {0, 4, 8}, {2, 4, 6}
        };
        for (int[] pattern : winPatterns) {
            if (board[pattern[0]] == mark &&
                    board[pattern[1]] == mark &&
                    board[pattern[2]] == mark) {
                return true;
            }
        }
        return false;
    }

    /**
     * Checks if the board is full (no more empty cells).
     *
     * @return true if the board is full, false otherwise
     */
    private boolean isBoardFull() {
        for (char cell : board) {
            if (cell != Mark.PLAYER.getSymbol() && cell != Mark.AI.getSymbol()) {
                return false;
            }
        }
        return true;
    }
}
