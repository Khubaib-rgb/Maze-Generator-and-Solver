import java.util.Random;

/** Carves a maze using recursive backtracking. */
public class MazeGenerator {
    private static final int[][] STEPS = { {-2, 0}, {0, 2}, {2, 0}, {0, -2} };
    private final Random random = new Random();

    public Maze generate(int rows, int cols) {
        Maze maze = new Maze(rows, cols);
        carve(maze, 1, 1);
        addShortcuts(maze, rows * cols / 10);
        return maze;
    }

    private void carve(Maze maze, int r, int c) {
        maze.set(r, c, Maze.OPEN);
        int[] order = shuffledDirections();
        for (int i = 0; i < order.length; i++) {
            int dr = STEPS[order[i]][0];
            int dc = STEPS[order[i]][1];
            int nr = r + dr;
            int nc = c + dc;
            boolean inside = nr > 0 && nr < maze.getHeight() - 1
                          && nc > 0 && nc < maze.getWidth() - 1;
            if (inside && maze.get(nr, nc) == Maze.WALL) {
                maze.set(r + dr / 2, c + dc / 2, Maze.OPEN); // break the wall between
                carve(maze, nr, nc);
            }
        }
    }

    private int[] shuffledDirections() {
        int[] a = {0, 1, 2, 3};
        for (int i = a.length - 1; i > 0; i--) {
            int j = random.nextInt(i + 1);
            int temp = a[i];
            a[i] = a[j];
            a[j] = temp;
        }
        return a;
    }

    /** Removes a few extra walls so there is more than one route. */
    private void addShortcuts(Maze maze, int count) {
        int removed = 0;
        int attempts = 0;
        while (removed < count && attempts < 10000) {
            attempts++;
            int r = 1 + random.nextInt(maze.getHeight() - 2);
            int c = 1 + random.nextInt(maze.getWidth() - 2);
            boolean betweenRooms = (r + c) % 2 == 1;
            if (betweenRooms && maze.get(r, c) == Maze.WALL) {
                maze.set(r, c, Maze.OPEN);
                removed++;
            }
        }
    }
}
