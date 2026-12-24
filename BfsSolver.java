/** Breadth-first search: spreads out level by level, so its path is the shortest. */
public class BfsSolver extends Solver {

    public String name() { return "Breadth-First Search (queue)"; }

    public boolean solve(Maze maze) {
        int h = maze.getHeight();
        int w = maze.getWidth();
        int start = w + 1;                     // cell (r, c) is stored as r * w + c
        int exit = (h - 2) * w + (w - 2);
        int[] parent = new int[h * w];         // 0 means "not visited yet"
        IntQueue queue = new IntQueue(h * w);

        explored = 0;
        pathLength = 0;
        parent[start] = start;
        queue.add(start);

        while (!queue.isEmpty()) {
            int cell = queue.remove();
            explored++;
            if (cell == exit) {
                drawPath(maze, parent, start, exit);
                return true;
            }
            for (int i = 0; i < MOVES.length; i++) {
                int r = cell / w + MOVES[i][0];
                int c = cell % w + MOVES[i][1];
                if (maze.isOpen(r, c) && parent[r * w + c] == 0) {
                    parent[r * w + c] = cell;
                    queue.add(r * w + c);
                }
            }
        }
        return false;
    }

    /** Walks backwards from the exit to the start using the parent array. */
    private void drawPath(Maze maze, int[] parent, int start, int exit) {
        int w = maze.getWidth();
        int cell = exit;
        while (true) {
            maze.set(cell / w, cell % w, Maze.PATH);
            pathLength++;
            if (cell == start) break;
            cell = parent[cell];
        }
    }
}
