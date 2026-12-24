import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.println("=== MAZE GENERATOR AND SOLVER ===");
        int rows = readSize(in, "Rows (5 to 30): ", 30);
        int cols = readSize(in, "Columns (5 to 30): ", 30);

        Maze maze = new MazeGenerator().generate(rows, cols);
        System.out.println("\nYour maze (S = start, E = exit):");
        maze.print();

        Solver[] solvers = { new DfsSolver(), new BfsSolver() };
        for (int i = 0; i < solvers.length; i++) {
            Maze copy = new Maze(maze);
            boolean solved = solvers[i].solve(copy);
            System.out.println("\n" + solvers[i].name());
            if (solved) copy.print();
            else System.out.println("No path found.");
            System.out.println("Cells explored: " + solvers[i].getExplored()
                    + " | Path length: " + solvers[i].getPathLength());
        }
    }

    /** Keeps asking until the user types a whole number in range. */
    private static int readSize(Scanner in, String prompt, int max) {
        while (true) {
            System.out.print(prompt);
            if (in.hasNextInt()) {
                int n = in.nextInt();
                if (n >= 5 && n <= max) return n;
            } else if (in.hasNext()) {
                in.next();
            } else {
                System.exit(0);
            }
            System.out.println("Please enter a number from 5 to " + max + ".");
        }
    }
}
