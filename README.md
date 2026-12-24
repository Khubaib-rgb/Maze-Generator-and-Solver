<div align="center">

# Maze Generator and Solver

**A Java console app that builds random mazes and solves them with DFS and BFS**

![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)

![DFS and BFS solving the same maze](docs/maze-demo.gif)

*Animation drawn from a real run. The program itself prints text in the console.*

</div>

## Table of contents
- [Features](#features)
- [How it works](#how-it-works)
- [Benchmark](#benchmark)
- [How to run](#how-to-run)
- [Project structure](#project-structure)
- [Roadmap](#roadmap)

## Features
- Random mazes using recursive backtracking
- Extra shortcuts, so there can be more than one route
- Depth-First Search (recursion)
- Breadth-First Search (array-based queue), which finds a shortest path
- Input validation for maze size

## How it works

```mermaid
flowchart LR
    A[Enter size] --> B[Generate maze]
    B --> C[Copy the maze]
    C --> D[DFS solver]
    C --> E[BFS solver]
    D --> F[Print path and counts]
    E --> F
```

### 1. Building the maze
The grid starts full of walls. The generator visits a room, picks a random neighbour it has not visited, breaks the wall between them and repeats. At a dead end, recursion takes it back to the last room with an unvisited neighbour. A few extra walls are then removed to create more routes.

### 2. Solving it

| | Depth-First Search | Breadth-First Search |
|---|---|---|
| Idea | Follow one route, backtrack if stuck | Spread out one step at a time |
| Structure | Call stack (recursion) | Queue |
| Shortest path? | Not guaranteed | Yes |
| Worst-case time | O(rows x cols) | O(rows x cols) |

### Class design
```mermaid
classDiagram
    Solver <|-- DfsSolver
    Solver <|-- BfsSolver
    BfsSolver ..> IntQueue
    Solver ..> Maze
    MazeGenerator ..> Maze
```

## Benchmark
Averages over 1000 random mazes per size. Lengths are counted in grid cells.

| Maze size | DFS explored | DFS path | BFS explored | BFS path |
|---|---|---|---|---|
| 10 x 10 | 95 | 73 | 173 | 51 |
| 20 x 20 | 298 | 204 | 769 | 106 |
| 30 x 30 | 609 | 378 | 1803 | 162 |

## Final result
![Finished paths](docs/result.png)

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

## Roadmap
- [ ] Time both solvers with `System.nanoTime()`
- [ ] Save and load mazes from a text file
- [ ] Add an A* solver

## Author
Khubaib Ahmed
