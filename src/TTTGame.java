import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JLabel;
import javax.swing.JButton;
import javax.swing.SwingUtilities;
import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.awt.Font;
import java.awt.event.ActionListener;

public class TTTGame extends JFrame {
    private final TTTBoard board;
    private final TTTTileButton[][] buttons;
    private final JLabel statusLabel;
    private final JButton resetButton;

    public TTTGame() {
        super("Tic Tac Toe");
        board = new TTTBoard();
        buttons = new TTTTileButton[3][3];

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Center: board panel
        JPanel boardPanel = new JPanel(new GridLayout(3, 3));
        ActionListener tileListener = e -> {
            TTTTileButton btn = (TTTTileButton) e.getSource();
            handleTileClick(btn.getRow(), btn.getCol(), btn);
        };

        for (int r = 0; r < 3; r++) {
            for (int c = 0; c < 3; c++) {
                TTTTileButton btn = new TTTTileButton(r, c);
                btn.addActionListener(tileListener);
                buttons[r][c] = btn;
                boardPanel.add(btn);
            }
        }

        add(boardPanel, BorderLayout.CENTER);

        // South: status + reset
        JPanel bottomPanel = new JPanel(new BorderLayout());

        statusLabel = new JLabel("Player X's turn");
        statusLabel.setFont(new Font("Arial", Font.PLAIN, 18));
        bottomPanel.add(statusLabel, BorderLayout.CENTER);

        resetButton = new JButton("Reset");
        resetButton.addActionListener(e -> resetGame());
        bottomPanel.add(resetButton, BorderLayout.EAST);

        add(bottomPanel, BorderLayout.SOUTH);

        pack();
        setLocationRelativeTo(null);
        setResizable(false);
    }

    private void handleTileClick(int row, int col, TTTTileButton button) {
        if (!board.isCellEmpty(row, col) || board.getGameState() != GameState.IN_PROGRESS) {
            return;
        }

        Player current = board.getCurrentPlayer();
        boolean moveMade = board.makeMove(row, col);
        if (!moveMade) {
            return;
        }

        button.setPlayerSymbol(current);
        button.setEnabled(false);

        updateStatus();
        if (board.getGameState() != GameState.IN_PROGRESS) {
            disableAllTiles();
        }
    }

    private void updateStatus() {
        GameState state = board.getGameState();
        switch (state) {
            case IN_PROGRESS:
                statusLabel.setText("Player " + board.getCurrentPlayer().getSymbol() + "'s turn");
                break;
            case X_WON:
                statusLabel.setText("Player X wins!");
                break;
            case O_WON:
                statusLabel.setText("Player O wins!");
                break;
            case DRAW:
                statusLabel.setText("It's a draw!");
                break;
        }
    }

    private void disableAllTiles() {
        for (int r = 0; r < 3; r++) {
            for (int c = 0; c < 3; c++) {
                buttons[r][c].setEnabled(false);
            }
        }
    }

    private void resetGame() {
        board.reset();
        for (int r = 0; r < 3; r++) {
            for (int c = 0; c < 3; c++) {
                buttons[r][c].resetTile();
            }
        }
        statusLabel.setText("Player X's turn");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            TTTGame game = new TTTGame();
            game.setVisible(true);
        });
    }
}
