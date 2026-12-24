package algorithms;

import model.Graph;
import model.Vertex;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class DFS {
        public static List<Vertex> dfs(Graph graph, int startId) {
            Set<Integer> visited = new HashSet<>();
            List<Vertex> order = new ArrayList<>();
            dfsHelper(graph, startId, visited, order);
            return order;

    }
    private static void dfsHelper(Graph graph, int startVertex, Set<Integer> visited, List<Vertex> order) {
        visited.add(startVertex);
        order.add(graph.getVertex(startVertex));
        for (Vertex neighbor : graph.getNeighbors(startVertex)) {
            if (!visited.contains(neighbor.getId())) {
                dfsHelper(graph, neighbor.getId(), visited, order);
            }
        }
    }
}
