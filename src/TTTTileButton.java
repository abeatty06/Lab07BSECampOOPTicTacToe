import javax.swing.JButton;
import java.awt.Font;

public class TTTTileButton extends JButton {
    private final int row;
    private final int col;

    public TTTTileButton(int row, int col) {
        super("");
        this.row = row;
        this.col = col;
        setFont(new Font("Arial", Font.BOLD, 48));
        setFocusPainted(false);
    }

    public int getRow() {
        return row;
    }

    public int getCol() {
        return col;
    }

    public void setPlayerSymbol(Player player) {
        setText(player == null ? "" : player.getSymbol());
    }

    public void resetTile() {
        setText("");
        setEnabled(true);
    }
}
