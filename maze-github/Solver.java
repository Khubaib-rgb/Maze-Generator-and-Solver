/** Common parent for every maze-solving algorithm. */
public abstract class Solver {
    protected static final int[][] MOVES = { {-1, 0}, {0, 1}, {1, 0}, {0, -1} };
    protected int explored;
    protected int pathLength;

    /** Draws the path on the maze. Returns false if there is no path. */
    public abstract boolean solve(Maze maze);

    public abstract String name();

    public int getExplored()   { return explored; }
    public int getPathLength() { return pathLength; }
}
