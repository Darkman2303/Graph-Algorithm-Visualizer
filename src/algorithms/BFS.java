package algorithms;

import model.*;
import java.util.*;

public class BFS {
    public static List<Vertex> bfs(Graph graph, Vertex start) {
        if (start == null || graph.getVertex(start.getId()) != start) {
            throw new IllegalArgumentException("Vertex not found");
        }

        List<Vertex> order = new ArrayList<>();
        Set<Vertex> seen = new HashSet<>();
        Queue<Vertex> queue = new ArrayDeque<>();

        order.add(start);
        seen.add(start);
        queue.add(start);

        while (!queue.isEmpty()) {
            Vertex current = queue.poll();
            for (Vertex neighbor : graph.getNeighbors(current.getId())) {
                if (seen.add(neighbor)) {
                    order.add(neighbor);
                    queue.add(neighbor);
                }
            }
        }

        return order;
    }
}
