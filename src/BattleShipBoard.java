import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class BattleShipBoard {
    private final char[][] grid = new char[10][10];
    private final List<Ship> ships = new ArrayList<>();
    private final int[] SHIP_SIZES = {5, 4, 3, 3, 2};
    private final Random rand = new Random();

    public BattleShipBoard() {
        reset();
    }

    public void reset() {
        for (int r = 0; r < 10; r++)
            for (int c = 0; c < 10; c++)
                grid[r][c] = '.';
        ships.clear();
        placeShips();
    }

    private void placeShips() {
        for (int size : SHIP_SIZES) {
            boolean placed = false;
            while (!placed) {
                boolean horizontal = rand.nextBoolean();
                int row = rand.nextInt(10);
                int col = rand.nextInt(10);
                if (canPlaceShip(row, col, size, horizontal)) {
                    Ship s = new Ship(size);
                    for (int i = 0; i < size; i++) {
                        int r = row + (horizontal ? 0 : i);
                        int c = col + (horizontal ? i : 0);
                        grid[r][c] = 'S';
                        s.addCell(r, c);
                    }
                    ships.add(s);
                    placed = true;
                }
            }
        }
    }

    private boolean canPlaceShip(int row, int col, int size, boolean horizontal) {
        if (horizontal && col + size > 10) return false;
        if (!horizontal && row + size > 10) return false;
        for (int i = 0; i < size; i++) {
            int r = row + (horizontal ? 0 : i);
            int c = col + (horizontal ? i : 0);
            if (grid[r][c] == 'S') return false;
        }
        return true;
    }

    public boolean hasShip(int row, int col) {
        return grid[row][col] == 'S';
    }

    public List<Ship> getShips() { return ships; }
}
