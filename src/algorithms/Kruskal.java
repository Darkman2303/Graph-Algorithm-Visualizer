package algorithms;

import model.Edge;
import model.Graph;
import model.Vertex;

import java.util.*;

public class Kruskal {
    public static List<Edge> spanningTree(Graph graph) {
        if(graph.isDirected()) {
            throw new IllegalArgumentException("Graph must be undirected");
        }

        Map<Integer, Integer> parent = new HashMap<>();
        for (Vertex vertex : graph.getVertices()) {
            parent.put(vertex.getId(), vertex.getId());
        }

        List<Edge> edges = graph.getEdges();
        edges.sort(Comparator.comparingDouble(Edge::getWeight));

        List<Edge> result = new ArrayList<>();
        for (Edge edge : edges) {
            int sourceId = edge.getSource().getId();
            int targetId = edge.getTarget().getId();
            int a = find(parent, sourceId);
            int b = find(parent, targetId);
            if (a != b) {
                result.add(edge);
                parent.put(a, b);
            }
        }

        return result;
    }

    private static int find(Map<Integer, Integer> parent, int id) {
        while (parent.get(id) != id) {
            parent.put(id, parent.get(parent.get(id)));
            id = parent.get(id);
        }
        return id;
    }
}