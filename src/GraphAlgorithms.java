import java.awt.*;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public final class GraphAlgorithms {
    private GraphAlgorithms() {}

    static class DijkstraResult {
        double length;
        ArrayList<Integer> path;
    }

    public static double dijkstraLength(Graph g, int from, int to) {
        return aDijkstra(g, from, to).length;
    }

    public static ArrayList<Integer> dijkstraPath(Graph g, int from, int to) {
        return aDijkstra(g, from, to).path;
    }

    private static DijkstraResult aDijkstra(Graph g, int from, int to) {
        long opCount = 0;
        int vCount = g.getV();
        double[] dist = new double[vCount];
        boolean[] visited = new boolean[vCount];
        int[] parents = new int[vCount];
        opCount += 4;

        Arrays.fill(visited, false);
        Arrays.fill(parents, -1);
        Arrays.fill(dist, Graph.INF);
        opCount += vCount * 3;

        dist[from] = 0;
        opCount++;

        for (int i = 0; i < vCount; i++) {
            opCount++;
            int nearest = -1;
            opCount++;
            for (int k = 0; k < vCount; k++) {
                opCount++;
                if (!visited[k] && (nearest == -1 || dist[k] < dist[nearest])) {
                    nearest = k;
                    opCount++;
                }
            }

            if (nearest == -1 || dist[nearest] >= Graph.INF) {
                opCount++;
                break;
            }

            visited[nearest] = true;
            opCount++;
            if (nearest == to) {
                opCount++;
                break;
            }

            for (int neighbor : g.adj(nearest)) {
                opCount++;
                double weight = g.getWeight(nearest, neighbor);
                opCount++;
                if (weight < 0) {
                    System.out.println("Дейкстра не работает с отрицательными весами! Ребро (" + nearest + " -> " + neighbor + ") имеет вес " + weight);
                    return new DijkstraResult();
                }
                if (dist[nearest] + weight < dist[neighbor]) {
                    dist[neighbor] = dist[nearest] + weight;
                    parents[neighbor] = nearest;
                    opCount += 2;
                }
            }
        }
        DijkstraResult dijkstraResult = new DijkstraResult();
        dijkstraResult.length = dist[to];
        opCount += 2;

        for (int v = to; v != -1; v = parents[v]) {
            opCount++;
        }
        ArrayList<Integer> path = new ArrayList<>();
        for (int v = to; v != -1; v = parents[v]) {
            path.add(v);
            opCount++;
        }
        java.util.Collections.reverse(path);
        dijkstraResult.path = path;
        opCount += 2;

        System.out.println("Декстры количествоопераций: " + opCount);
        return dijkstraResult;
    }

    private static double[][] floyd(Graph g) {
        long opCount = 0;
        int v = g.getV();
        double[][] dist = new double[v][v];
        opCount += 2;

        for (int i = 0; i < v; i++) {
            opCount++;
            for (int j = 0; j < v; j++) {
                opCount++;
                if (i == j) {
                    dist[i][j] = 0;
                    opCount++;
                } else {
                    dist[i][j] = g.getWeight(i, j);
                    opCount++;
                }
            }
        }
        for (int k = 0; k < v; k++) {
            opCount++;
            for (int i = 0; i < v; i++) {
                opCount++;
                for (int j = 0; j < v; j++) {
                    opCount++;
                    if (dist[i][k] + dist[k][j] < dist[i][j]) {
                        dist[i][j] = dist[i][k] + dist[k][j];
                        opCount++;
                    }
                }
            }
        }
        System.out.println("Флойд-Уоршелл количество операций: " + opCount);
        return dist;
    }

    public static double floyLength(Graph g, int from, int to) {
        double[][] dist = floyd(g);
        return dist[from][to];
    }

    public static double bellmanFordLength(Graph g, int from, int to) {
        long opCount = 0;
        int vCount = g.getV();
        double[] dist = new double[vCount];
        Arrays.fill(dist, Graph.INF);
        dist[from] = 0;
        opCount += vCount + 3;

        for (int i = 1; i < vCount; i++) {
            opCount++;
            for (int u = 0; u < vCount; u++) {
                opCount++;
                for (int v : g.adj(u)) {
                    opCount++;
                    double weight = g.getWeight(u, v);
                    opCount++;
                    if (dist[u] != Graph.INF && dist[u] + weight < dist[v]) {
                        dist[v] = dist[u] + weight;
                        opCount++;
                    }
                }
            }
        }
        for (int u = 0; u < vCount; u++) {
            opCount++;
            for (int v : g.adj(u)) {
                opCount++;
                if (dist[u] != Graph.INF && dist[u] + g.getWeight(u, v) < dist[v]) {
                    System.out.println("Найден отрицательный цикл!");
                    System.out.println("Беллман-Форд количество операций: " + opCount);
                    return Double.NEGATIVE_INFINITY;
                }
            }
        }

        System.out.println("Беллман-Форд количество операций: " + opCount);
        return dist[to];
    }

    private static long hamiltonOpCount = 0;

    public static List<int[]> findHamiltonianCycles(Graph g) {
        hamiltonOpCount = 0;
        List<int[]> results = new ArrayList<>();
        int vCount = g.getV();
        int[] path = new int[vCount];
        boolean[] visited = new boolean[vCount];

        path[0] = 0;
        visited[0] = true;
        hamiltonOpCount += 5;

        backtrackHamilton(g, 1, path, visited, results);

        System.out.println("FindHamiltonianCycles operations: " + hamiltonOpCount);
        return results;
    }

    public static ArrayList<Integer> findSingleHamiltonianCycle(Graph g) {
        hamiltonOpCount = 0;
        int vCount = g.getV();
        int[] path = new int[vCount + 1];
        boolean[] visited = new boolean[vCount];
        ArrayList<Integer> result = new ArrayList<>();

        path[0] = 0;
        visited[0] = true;
        hamiltonOpCount += 5;

        if (searchHamilton(g, 1, path, visited)) {
            for (int v : path) {
                result.add(v);
                hamiltonOpCount++;
            }
        }
        System.out.println("FindSingleHamiltonianCycle operations: " + hamiltonOpCount);
        return result;
    }

    private static boolean searchHamilton(Graph g, int k, int[] path, boolean[] visited) {
        hamiltonOpCount++;
        int vCount = g.getV();
        int lastVertex = path[k - 1];
        hamiltonOpCount += 2;

        for (int neighbor : g.adj(lastVertex)) {
            hamiltonOpCount++;
            if (k == vCount) {
                hamiltonOpCount++;
                if (neighbor == path[0]) {
                    path[k] = path[0];
                    hamiltonOpCount++;
                    return true;
                }
            } else if (!visited[neighbor]) {
                visited[neighbor] = true;
                path[k] = neighbor;
                hamiltonOpCount += 2;

                if (searchHamilton(g, k + 1, path, visited)) {
                    return true;
                }

                visited[neighbor] = false;
                hamiltonOpCount++;
            }
        }
        return false;
    }

    private static void backtrackHamilton(Graph g, int k, int[] path, boolean[] visited, List<int[]> results) {
        hamiltonOpCount++;
        int vCount = g.getV();
        int lastVertex = path[k - 1];
        hamiltonOpCount += 2;

        for (int neighbor : g.adj(lastVertex)) {
            hamiltonOpCount++;
            if (k == vCount) {
                hamiltonOpCount++;
                if (neighbor == path[0]) {
                    results.add(path.clone());
                    hamiltonOpCount++;
                }
            } else if (!visited[neighbor]) {
                visited[neighbor] = true;
                path[k] = neighbor;
                hamiltonOpCount += 2;

                backtrackHamilton(g, k + 1, path, visited, results);

                visited[neighbor] = false;
                hamiltonOpCount++;
            }
        }
    }

    public static int[] nearestNeighbor(Graph g, int start) {
        long opCount = 0;
        int vCount = g.getV();
        boolean[] visited = new boolean[vCount];
        int[] path = new int[vCount + 1];

        int current = start;
        visited[current] = true;
        path[0] = current;
        double totalWeight = 0;
        opCount += 6;

        for (int i = 1; i < vCount; i++) {
            opCount++;
            int nextVertex = -1;
            double minWeight = Double.POSITIVE_INFINITY;
            opCount += 2;

            for (int neighbor : g.adj(current)) {
                opCount++;
                if (!visited[neighbor]) {
                    double weight = g.getWeight(current, neighbor);
                    opCount++;
                    if (weight < minWeight) {
                        minWeight = weight;
                        nextVertex = neighbor;
                        opCount += 2;
                    }
                }
            }

            if (nextVertex != -1) {
                visited[nextVertex] = true;
                totalWeight += minWeight;
                path[i] = nextVertex;
                current = nextVertex;
                opCount += 4;
            } else {
                System.out.println("Тупик!");
                System.out.println("NearestNeighbor operations: " + opCount);
                return null;
            }
        }
        if (g.hasEdge(current, start)) {
            totalWeight += g.getWeight(current, start);
            path[vCount] = start;
            opCount += 3;
            System.out.print("Путь (Сосед): ");
            for (int v : path) System.out.print(v + " ");
            System.out.println("\nСтоимость: " + totalWeight);
            System.out.println("NearestNeighbor operations: " + opCount);
            return path;
        } else {
            System.out.println("Метод соседа: Нет пути назад в стартовый город.");
            System.out.println("NearestNeighbor operations: " + opCount);
            return null;
        }
    }

    public static class TSPBranchAndBound {
        private static double minCost;
        private static int[] bestPath;
        private static long bbOpCount = 0;

        public static int[] solveTSP(Graph g) {
            bbOpCount = 0;
            int vCount = g.getV();
            minCost = Graph.INF;
            bestPath = null;

            int[] path = new int[vCount + 1];
            boolean[] visited = new boolean[vCount];

            path[0] = 0;
            visited[0] = true;
            bbOpCount += 7;

            branchAndBoundDFS(g, 1, 0, path, visited);

            System.out.println("TSPBranchAndBound operations: " + bbOpCount);
            if (bestPath != null) {
                System.out.print("Путь (Ветви и Границы): ");
                for (int v : bestPath) System.out.print(v + " ");
                System.out.println("\nМинимальная стоимость: " + minCost);
                return bestPath;
            } else {
                System.out.println("Метод ветвей и границ: Решение не найдено.");
                return null;
            }
        }

        private static void branchAndBoundDFS(Graph g, int level, double currentCost, int[] path, boolean[] visited) {
            bbOpCount++;
            int vCount = g.getV();
            int lastVertex = path[level - 1];
            bbOpCount += 2;

            if (currentCost >= minCost) {
                return;
            }

            if (level == vCount) {
                double returnWeight = g.getWeight(lastVertex, 0);
                bbOpCount++;
                if (returnWeight != Graph.INF) {
                    double totalCost = currentCost + returnWeight;
                    bbOpCount++;
                    if (totalCost < minCost) {
                        minCost = totalCost;
                        path[vCount] = 0;
                        bestPath = path.clone();
                        bbOpCount += 3;
                    }
                }
                return;
            }

            for (int nextVertex = 0; nextVertex < vCount; nextVertex++) {
                bbOpCount++;
                if (!visited[nextVertex]) {
                    double edgeWeight = g.getWeight(lastVertex, nextVertex);
                    bbOpCount++;

                    if (edgeWeight != Graph.INF) {
                        if (currentCost + edgeWeight < minCost) {
                            visited[nextVertex] = true;
                            path[level] = nextVertex;
                            bbOpCount += 2;

                            branchAndBoundDFS(g, level + 1, currentCost + edgeWeight, path, visited);

                            visited[nextVertex] = false;
                            bbOpCount++;
                        }
                    }
                }
            }
        }
    }

    public void colorGraph(Graph g) {
        long opCount = 0;
        Color[] palette = {
                Color.RED, Color.GREEN, Color.BLUE, Color.MAGENTA,
                Color.ORANGE, Color.CYAN, Color.PINK, Color.YELLOW
        };
        Vertex[] vertices = g.getVertices();
        int vCount = g.getV();
        opCount += 3;

        for (Vertex v : vertices) {
            v.setColorIndex(-1);
            v.setColor(Color.WHITE);
            opCount += 2;
        }
        for (int i = 0; i < vCount; i++) {
            opCount++;
            boolean[] used = new boolean[vCount];
            opCount += vCount;

            for (int neighbor : g.adj(i)) {
                opCount++;
                int cIdx = vertices[neighbor].getColorIndex();
                opCount++;
                if (cIdx != -1) {
                    used[cIdx] = true;
                    opCount++;
                }
            }
            int firstFree = 0;
            opCount++;
            while (used[firstFree]) {
                firstFree++;
                opCount++;
            }
            vertices[i].setColorIndex(firstFree);
            vertices[i].setColor(palette[firstFree % palette.length]);
            opCount += 2;
        }
        System.out.println("ColorGraph operations: " + opCount);
    }
}
