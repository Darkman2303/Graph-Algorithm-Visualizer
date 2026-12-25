package algorithms;

import model.Edge;
import model.Graph;
import model.Vertex;

import java.util.*;

public class Prim {
    public static List<Edge> spanningTree(Graph graph, int startId) {
        Set<Integer> inTree = new HashSet<>();
        List<Edge> result = new ArrayList<>();
        PriorityQueue<Edge> queue =
                new PriorityQueue<>(Comparator.comparingDouble(Edge::getWeight));
        if (graph.isDirected()) {
            throw new IllegalArgumentException("Graph must be undirected");
        }
        if (graph.getVertex(startId) == null) {
            throw new IllegalArgumentException("Vertex not found");
        }
        inTree.add(startId);
        queue.addAll(graph.getOutgoingEdges(startId));
        while (!queue.isEmpty()) {
            Edge edge = queue.poll();
            int sourceId = edge.getSource().getId();
            int targetId = edge.getTarget().getId();

            if (inTree.contains(sourceId) && inTree.contains(targetId)) {
                continue; // оба конца уже в дереве, пропускаем
            }

            // определяем новый конец, который ещё не в дереве
            int newId = inTree.contains(sourceId) ? targetId : sourceId;

            // добавляем ребро в результат и новый конец в дерево
            result.add(edge);
            inTree.add(newId);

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
}
