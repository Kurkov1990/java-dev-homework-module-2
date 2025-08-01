package player;

import model.Mark;

import java.util.logging.Logger;

public class AiPlayer implements Player {
    private static final Logger logger = Logger.getLogger(AiPlayer.class.getName());

    /**
     * Chooses a random available spot and places the AI mark.
     *
     * @param board current game board array
     */
    @Override
    public void makeMove(char[] board) {
        logger.info("AI is making a move...");
        while (true) {
            int move = java.util.concurrent.ThreadLocalRandom.current().nextInt(0, 9);
            if (board[move] != Mark.PLAYER.getSymbol() && board[move] != Mark.AI.getSymbol()) {
                board[move] = Mark.AI.getSymbol();
                break;
            }
        }
    }

}
