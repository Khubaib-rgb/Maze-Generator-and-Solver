<div align="center">

# Maze Generator and Solver

**A Java console app that builds random mazes and solves them with DFS and BFS**

![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)

![DFS and BFS solving the same maze](docs/maze-demo.gif)

</div>

## Features
- Random mazes using recursive backtracking
- Extra shortcuts, so there can be more than one route
- Depth-First Search (recursion)
- Breadth-First Search (array-based queue), which finds a shortest path
- Input validation for maze size

## Sample run (12 x 18 maze)
| Algorithm | Cells explored | Path length (cells) |
|---|---|---|
| Depth-First Search | 154 | 113 |
| Breadth-First Search | 408 | 77 |

Results change with every maze. The animation is drawn from a real run; the program itself prints text in the console.

## How to run
```bash
git clone https://github.com/YOUR-USERNAME/maze-generator-solver.git
cd maze-generator-solver
javac *.java
java Main
```

## Project structure
| File | Job |
|---|---|
| `Main.java` | Input and output |
| `Maze.java` | The 2D grid |
| `MazeGenerator.java` | Creates the maze |
| `Solver.java` | Abstract parent class |
| `DfsSolver.java`, `BfsSolver.java` | The two algorithms |
| `IntQueue.java` | Queue used by BFS |

## Concepts used
2D arrays, recursion, backtracking, queues, inheritance, abstraction

## Author
Khubaib Ahmed
