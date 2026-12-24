/** Depth-first search: follow one route to the end, backtrack if stuck. */
public class DfsSolver extends Solver {
    private boolean[][] visited;

    public String name() { return "Depth-First Search (recursion)"; }

    public boolean solve(Maze maze) {
        visited = new boolean[maze.getHeight()][maze.getWidth()];
        explored = 0;
        pathLength = 0;
        return search(maze, 1, 1);
    }

    private boolean search(Maze maze, int r, int c) {
        if (!maze.isOpen(r, c) || visited[r][c]) return false;
        visited[r][c] = true;
        explored++;

        boolean atExit = r == maze.getHeight() - 2 && c == maze.getWidth() - 2;
        boolean found = atExit;
        for (int i = 0; i < MOVES.length && !found; i++) {
            found = search(maze, r + MOVES[i][0], c + MOVES[i][1]);
        }
        if (found) {
            maze.set(r, c, Maze.PATH);
            pathLength++;
        }
        return found;
    }
}
