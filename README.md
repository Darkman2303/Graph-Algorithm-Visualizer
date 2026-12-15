# Graph Algorithm Visualizer

A Java project for exploring graph algorithms, comparing shortest-path computations, and visualizing weighted graphs. Originally developed as a university coursework project.

## Project status

Early development. The current entry point runs a console demonstration. A prototype Swing visualization component is included but is not yet connected to the main application.

## Implemented algorithms

- Dijkstra's algorithm
- Floyd–Warshall algorithm
- Bellman–Ford algorithm
- Hamiltonian cycle search
- Nearest-neighbor heuristic
- Travelling salesman problem (branch and bound)
- Greedy graph coloring

The project also includes graph generation, loading weighted graphs from text files, operation counting and execution-time measurements for shortest-path algorithms.

## Getting started

Requirements: JDK 21 or compatible newer JDK. No external dependencies are required for the initial version.

From the project root:

```sh
javac -encoding UTF-8 -d out src/*.java
java -cp out Main
```

Alternatively, open the project in IntelliJ IDEA, mark `src` as a Sources Root if necessary, and run `Main.java` with the project root as the working directory.

The demo loads `graph_data.txt` and compares the shortest-path distance from vertex 1 to vertex 99. All three algorithms return 64.0 for the included input. Execution times vary by machine and run; the current timing code is a basic demonstration, not a rigorous benchmark.

## Roadmap

- [ ] Configure Gradle and add automated tests with JUnit
- [ ] Review and fix edge cases in graph algorithms
- [ ] Separate the graph model, algorithms, and user interface
- [ ] Develop an interactive JavaFX interface
- [ ] Add step-by-step algorithm visualization
- [ ] Improve performance measurements and documentation
