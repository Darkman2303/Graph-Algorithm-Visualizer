import java.awt.*;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.*;

public class Graph {
    private final int vCount;
    private int eCount;
    private final double[] matrix;
    private final boolean isDirected;
    private Vertex[] vertices;
    public static final double INF = Double.POSITIVE_INFINITY;

    public Graph(int vCount, boolean isDirected) {
        this.vCount = vCount;
        this.isDirected = isDirected;
        this.eCount = 0;
        this.matrix = new double[vCount*vCount];
        Arrays.fill(matrix, INF);
    }

    private int getIndex(int v, int w) {
        return v * vCount + w;
    }

    public boolean hasEdge(int v, int w) {
        if (isOutOfBounds(v) || isOutOfBounds(w)) return false;
        double val = getWeight(v, w);
        return val != INF;
    }
    public int getV() {
        return vCount;
    }

    public double getWeight(int v, int w) {
        if (isOutOfBounds(v) || isOutOfBounds(w)) return INF;
        return matrix[getIndex(v, w)];
    }

    public void insert(Edge e) {
        if (isOutOfBounds(e.v) || isOutOfBounds(e.w)) return;

        if (!hasEdge(e.v, e.w)) eCount++;

        matrix[getIndex(e.v, e.w)] = e.weight;

        if (!isDirected) {
            matrix[getIndex(e.w, e.v)] = e.weight;
        }
    }

    public void remove(Edge e) {
        if (isOutOfBounds(e.v) || isOutOfBounds(e.w)) return;
        if (hasEdge(e.v, e.w)) {
            matrix[getIndex(e.v, e.w)] = 0;
            if (!isDirected) matrix[getIndex(e.w, e.v)] = 0;
            eCount--;
        }
    }

    public void printMatrix() {
        for (int i = 0; i < vCount; i++) {
            for (int j = 0; j < vCount; j++) {
                System.out.print(matrix[getIndex(i, j)] + " ");
            }
            System.out.println();
        }
    }

    public static Graph loadFromFile(String path, boolean isDirected) throws FileNotFoundException {
        File file = new File(path);
        Scanner scanner = new Scanner(file);
        if (!scanner.hasNextInt()) return null;
        int vCount = scanner.nextInt();

        Graph graph = new Graph(vCount, isDirected);

        while (scanner.hasNext()) {
            int v = scanner.nextInt();
            int w = scanner.nextInt();
            double weight = scanner.nextDouble();

            graph.insert(new Edge(v, w, weight));
        }

        scanner.close();
        return graph;
    }
    public void saveToFile(String path) throws FileNotFoundException {
        File file = new File(path);
        try (PrintWriter writer = new PrintWriter(file)) {
            writer.println(vCount);

            for (int i = 0; i < vCount; i++) {
                for (int j = 0; j < vCount; j++) {
                    double weight = getWeight(i, j);

                    if (weight != INF) {
                        if (isDirected || i <= j) {
                            writer.printf("%d %d %d", i, j, weight);
                        }
                    }
                }
            }
        }
    }

    private boolean isOutOfBounds(int v) {
        return v < 0 || v >= vCount;
    }
    public Vertex[] getVertices() {
        return vertices;
    }

    public void setVertices(Vertex[] vertices) {
        this.vertices = vertices;
    }

    public Iterable<Integer> adj(final int v) {
        return () -> new Iterator<Integer>() {
            private int currentW = 0;

            @Override
            public boolean hasNext() {
                while (currentW < vCount) {
                    if (getWeight(v, currentW) != INF) {
                        return true;
                    }
                    currentW++;
                }
                return false;
            }

            @Override
            public Integer next() {
                if (!hasNext()) throw new NoSuchElementException();
                return currentW++;
            }
        };
    }

    public static class Edge {
        public final int v, w;
        public final double weight;
        public Edge(int v, int w, double weight) {
            this.v = v; this.w = w; this.weight = weight;
        }
        public Edge(Vertex v, Vertex w,  double weight) {
            this.v = v.getId();
            this.w = w.getId();
            this.weight = weight;
        }
    }
}
