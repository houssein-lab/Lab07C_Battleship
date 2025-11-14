import javax.swing.*;
import java.awt.*;

public class BattleShipGame {
    private final BattleShipBoard board = new BattleShipBoard();
    private int missCounter = 0;
    private int strikeCounter = 0;
    private int totalMiss = 0;
    private int totalHit = 0;

    public String fireAt(int row, int col) {
        if (board.hasShip(row, col)) {
            totalHit++;
            missCounter = 0;
            for (Ship s : board.getShips()) {
                if (s.contains(row, col)) {
                    s.registerHit();
                    if (s.isSunk())
                        JOptionPane.showMessageDialog(null, "You sunk a ship of size " + s.getCells().size() + "!");
                    break;
                }
            }
            if (isWin()) {
                JOptionPane.showMessageDialog(null, "All ships sunk! You win!");
            }
            return "HIT";
        } else {
            missCounter++;
            totalMiss++;
            if (missCounter >= 5) {
                missCounter = 0;
                strikeCounter++;
                if (strikeCounter >= 3) {
                    JOptionPane.showMessageDialog(null, "Three strikes! You lose!");
                }
            }
            return "MISS";
        }
    }

    public boolean isWin() {
        return board.getShips().stream().allMatch(Ship::isSunk);
    }

    public boolean isLoss() {
        return strikeCounter >= 3;
    }

    public void reset() {
        board.reset();
        missCounter = 0;
        strikeCounter = 0;
        totalMiss = 0;
        totalHit = 0;
    }

    public int getMissCounter() { return missCounter; }
    public int getStrikeCounter() { return strikeCounter; }
    public int getTotalMiss() { return totalMiss; }
    public int getTotalHit() { return totalHit; }
}
