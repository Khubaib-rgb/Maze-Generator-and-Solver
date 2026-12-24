/** The maze as a 2D character grid. Each "room" sits at an odd row and column. */
public class Maze {
    public static final char WALL = '#';
    public static final char OPEN = ' ';
    public static final char PATH = '.';

    private final char[][] grid;
    private final int height;
    private final int width;

    public Maze(int rows, int cols) {
        height = 2 * rows + 1;
        width = 2 * cols + 1;
        grid = new char[height][width];
        for (int r = 0; r < height; r++) {
            for (int c = 0; c < width; c++) {
                grid[r][c] = WALL;
            }
        }
    }

    /** Copy constructor, so each solver can draw on its own maze. */
    public Maze(Maze other) {
        height = other.height;
        width = other.width;
        grid = new char[height][width];
        for (int r = 0; r < height; r++) {
            for (int c = 0; c < width; c++) {
                grid[r][c] = other.grid[r][c];
            }
        }
    }

    public int getHeight() { return height; }
    public int getWidth()  { return width; }
    public char get(int r, int c) { return grid[r][c]; }
    public void set(int r, int c, char value) { grid[r][c] = value; }

    public boolean isOpen(int r, int c) {
        return r >= 0 && r < height && c >= 0 && c < width && grid[r][c] != WALL;
    }

    public void print() {
        for (int r = 0; r < height; r++) {
            StringBuilder line = new StringBuilder();
            for (int c = 0; c < width; c++) {
                char ch = grid[r][c];
                if (r == 1 && c == 1) ch = 'S';
                if (r == height - 2 && c == width - 2) ch = 'E';
                line.append(ch).append(ch == WALL ? WALL : ' ');
            }
            System.out.println(line);
        }
    }
}
