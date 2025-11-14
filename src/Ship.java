import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class Ship {
    private final List<Point> cells = new ArrayList<>();
    private int hits = 0;
    private final int size;

    public Ship(int size) {
        this.size = size;
    }

    public void addCell(int row, int col) {
        cells.add(new Point(row, col));
    }

    public boolean contains(int row, int col) {
        return cells.contains(new Point(row, col));
    }

    public void registerHit() {
        hits++;
    }

    public boolean isSunk() {
        return hits >= size;
    }

    public List<Point> getCells() {
        return cells;
    }
}
