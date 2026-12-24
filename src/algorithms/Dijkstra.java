package algorithms;

import model.Edge;
import model.Graph;
import model.Vertex;

import java.util.*;

public class Dijkstra {
    private record Item(int vertexId, double distance) {}

    public static Map<Integer, Double> distances(Graph graph, int startId) {
        Map<Integer, Double> dist = new LinkedHashMap<>();
        Set<Integer> done = new HashSet<>();
        PriorityQueue<Item> queue = new PriorityQueue<>(Comparator.comparingDouble(Item::distance));
            if (graph.getVertex(startId) == null) {
                throw new IllegalArgumentException("Vertex not found");
            }
            for (Edge edge : graph.getEdges()) {
                if (edge.getWeight() < 0) {
                    throw new IllegalArgumentException("Graph contains negative edge weight");
                }
            }
            for (Vertex vertexId : graph.getVertices()) {
                dist.put(vertexId.getId(), Double.POSITIVE_INFINITY);
            }
            dist.put(startId, 0.0);
            done.add(startId);
            queue.add(new Item(startId, 0));
            while (!queue.isEmpty()) {
                Item current = queue.poll();
                int currentVertexId = current.vertexId;
                double currentDistance = current.distance;

                if (currentDistance > dist.get(currentVertexId)) {
                    continue; // Skip if we have already found a shorter path
                }

                for (Edge edge : graph.getOutgoingEdges(currentVertexId)) {
                    int neighborId = edge.getOther(graph.getVertex(currentVertexId)).getId();
                    double newDistance = dist.get(currentVertexId) + edge.getWeight();

                    if (newDistance < dist.get(neighborId)) {
                        dist.put(neighborId, newDistance);
                        queue.add(new Item(neighborId, newDistance));
                    }
                }
            }
        return dist;
    }
}
