public class TTTBoard {
    private final Player[][] board;
    private Player currentPlayer;
    private GameState gameState;

    public TTTBoard() {
        board = new Player[3][3];
        reset();
    }

    public void reset() {
        for (int r = 0; r < 3; r++) {
            for (int c = 0; c < 3; c++) {
                board[r][c] = null;
            }
        }
        currentPlayer = Player.X;
        gameState = GameState.IN_PROGRESS;
    }

    public Player getCurrentPlayer() {
        return currentPlayer;
    }

    public GameState getGameState() {
        return gameState;
    }

    public Player getCell(int row, int col) {
        return board[row][col];
    }

    public boolean isCellEmpty(int row, int col) {
        return board[row][col] == null;
    }

    public boolean makeMove(int row, int col) {
        if (gameState != GameState.IN_PROGRESS) {
            return false;
        }
        if (!isCellEmpty(row, col)) {
            return false;
        }

        board[row][col] = currentPlayer;
        updateGameState(row, col);

        if (gameState == GameState.IN_PROGRESS) {
            currentPlayer = currentPlayer.next();
        }
        return true;
    }

    private void updateGameState(int lastRow, int lastCol) {
        if (hasWon(currentPlayer, lastRow, lastCol)) {
            gameState = (currentPlayer == Player.X) ? GameState.X_WON : GameState.O_WON;
        } else if (isFull()) {
            gameState = GameState.DRAW;
        } else {
            gameState = GameState.IN_PROGRESS;
        }
    }

    private boolean isFull() {
        for (int r = 0; r < 3; r++) {
            for (int c = 0; c < 3; c++) {
                if (board[r][c] == null) {
                    return false;
                }
            }
        }
        return true;
    }

    private boolean hasWon(Player player, int lastRow, int lastCol) {
        // Check row
        boolean win = true;
        for (int c = 0; c < 3; c++) {
            if (board[lastRow][c] != player) {
                win = false;
                break;
            }
        }
        if (win) return true;

        // Check column
        win = true;
        for (int r = 0; r < 3; r++) {
            if (board[r][lastCol] != player) {
                win = false;
                break;
            }
        }
        if (win) return true;

        // Check main diagonal
        if (lastRow == lastCol) {
            win = true;
            for (int i = 0; i < 3; i++) {
                if (board[i][i] != player) {
                    win = false;
                    break;
                }
            }
            if (win) return true;
        }

        // Check anti-diagonal
        if (lastRow + lastCol == 2) {
            win = true;
            for (int i = 0; i < 3; i++) {
                if (board[i][2 - i] != player) {
                    win = false;
                    break;
                }
            }
            if (win) return true;
        }

        return false;
    }
}
