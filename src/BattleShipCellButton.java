import javax.swing.*;
import java.awt.*;

public class BattleShipCellButton extends JButton {
    private final int row;
    private final int col;
    private String state = "BLANK"; // BLANK, MISS, HIT

    public BattleShipCellButton(int row, int col) {
        this.row = row;
        this.col = col;
        setBackground(new Color(173, 216, 230)); // light blue
        setPreferredSize(new Dimension(45, 45));
        setFont(new Font("Arial", Font.BOLD, 18));
    }

    public int getRow() { return row; }
    public int getCol() { return col; }

    public void setState(String s) {
        state = s;
        switch (s) {
            case "MISS" -> {
                setText("M");
                setBackground(Color.YELLOW);
            }
            case "HIT" -> {
                setText("X");
                setBackground(Color.RED);
            }
            default -> {
                setText("");
                setBackground(new Color(173, 216, 230));
            }
        }
        setEnabled(false);
    }

    public String getState() { return state; }
}

