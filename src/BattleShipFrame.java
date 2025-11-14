import javax.swing.*;
import java.awt.*;

public class BattleShipFrame extends JFrame {
    private final BattleShipGame game = new BattleShipGame();
    private final BattleShipCellButton[][] buttons = new BattleShipCellButton[10][10];
    private final JLabel lblMiss = new JLabel("Miss: 0");
    private final JLabel lblStrike = new JLabel("Strike: 0");
    private final JLabel lblTotalMiss = new JLabel("Total Miss: 0");
    private final JLabel lblTotalHit = new JLabel("Total Hit: 0");

    public BattleShipFrame() {
        setTitle("Battleship - Lab07C");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        JPanel boardPanel = new JPanel(new GridLayout(10, 10));
        for (int r = 0; r < 10; r++) {
            for (int c = 0; c < 10; c++) {
                BattleShipCellButton b = new BattleShipCellButton(r, c);
                buttons[r][c] = b;
                b.addActionListener(e -> handleClick((BattleShipCellButton) e.getSource()));
                boardPanel.add(b);
            }
        }

        JPanel stats = new JPanel(new GridLayout(2, 2, 5, 5));
        stats.add(lblMiss);
        stats.add(lblStrike);
        stats.add(lblTotalMiss);
        stats.add(lblTotalHit);

        JPanel control = new JPanel();
        JButton playAgain = new JButton("Play Again");
        JButton quit = new JButton("Quit");

        playAgain.addActionListener(e -> {
            int ans = JOptionPane.showConfirmDialog(this, "Start a new game?", "Confirm", JOptionPane.YES_NO_OPTION);
            if (ans == JOptionPane.YES_OPTION) resetGame();
        });

        quit.addActionListener(e -> {
            int ans = JOptionPane.showConfirmDialog(this, "Quit the game?", "Confirm", JOptionPane.YES_NO_OPTION);
            if (ans == JOptionPane.YES_OPTION) System.exit(0);
        });

        control.add(playAgain);
        control.add(quit);

        add(boardPanel, BorderLayout.CENTER);
        add(stats, BorderLayout.NORTH);
        add(control, BorderLayout.SOUTH);

        pack();
        setLocationRelativeTo(null);
        setResizable(false);
    }

    private void handleClick(BattleShipCellButton btn) {
        String result = game.fireAt(btn.getRow(), btn.getCol());
        btn.setState(result);
        updateLabels();

        if (game.isWin() || game.isLoss()) {
            int again = JOptionPane.showConfirmDialog(this, "Play again?", "Game Over", JOptionPane.YES_NO_OPTION);
            if (again == JOptionPane.YES_OPTION) resetGame();
            else System.exit(0);
        }
    }

    private void resetGame() {
        game.reset();
        for (int r = 0; r < 10; r++)
            for (int c = 0; c < 10; c++) {
                buttons[r][c].setEnabled(true);
                buttons[r][c].setState("BLANK");
            }
        updateLabels();
    }

    private void updateLabels() {
        lblMiss.setText("Miss: " + game.getMissCounter());
        lblStrike.setText("Strike: " + game.getStrikeCounter());
        lblTotalMiss.setText("Total Miss: " + game.getTotalMiss());
        lblTotalHit.setText("Total Hit: " + game.getTotalHit());
    }
}
