package algorithms;

import model.Edge;
import model.Graph;
import model.Vertex;

import java.util.*;

public class Prim {
    public static List<Edge> spanningTree(Graph graph, int startId, int edgeLimit) {
        Set<Integer> inTree = new HashSet<>();
        List<Edge> result = new ArrayList<>();
        Map<Integer, Integer> degree = new HashMap<>();
        PriorityQueue<Edge> queue =
                new PriorityQueue<>(Comparator.comparingDouble(Edge::getWeight));
        if (graph.isDirected()) {
            throw new IllegalArgumentException("Graph must be undirected");
        }
        if (graph.getVertex(startId) == null) {
            throw new IllegalArgumentException("Vertex not found");
        }
        if (edgeLimit < 1) {
            throw new IllegalArgumentException("Edge limit must be positive");
        }
        inTree.add(startId);
        queue.addAll(graph.getOutgoingEdges(startId));
        while (!queue.isEmpty()) {
            Edge edge = queue.poll();
            int sourceId = edge.getSource().getId();
            int targetId = edge.getTarget().getId();

            if (inTree.contains(sourceId) && inTree.contains(targetId)) {
                continue;
            }

            int oldId = inTree.contains(sourceId) ? sourceId : targetId;
            int newId = inTree.contains(sourceId) ? targetId : sourceId;

            if (degree.getOrDefault(oldId, 0) >= edgeLimit) {
                continue;   // у этой вершины мест больше нет
            }

            // добавляем ребро в результат и новый конец в дерево
            result.add(edge);
            inTree.add(newId);
            degree.merge(oldId, 1, Integer::sum);
            degree.merge(newId, 1, Integer::sum);

            Vertex newVertex = graph.getVertex(newId);
            for (Edge nextEdge : graph.getOutgoingEdges(newId)) {
                int otherId = nextEdge.getOther(newVertex).getId();
                if (!inTree.contains(otherId)) {
                    queue.offer(nextEdge);
                }
            }
        }

        return result;
    }
    public static List<Edge> spanningTree(Graph graph, int startId) {
        return spanningTree(graph, startId, Integer.MAX_VALUE);
    }
}
