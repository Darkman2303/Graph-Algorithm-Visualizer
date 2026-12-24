package algorithms;

import model.Graph;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class DijkstraTest {
    @Test
    void findsShortestDistances() {
        Graph g = new Graph();
        for (int i = 0; i < 5; i++) g.addVertex();
        g.addEdge(0, 1, 4);
        g.addEdge(0, 2, 1);
        g.addEdge(2, 1, 2);
        g.addEdge(1, 3, 5);

        var dist = Dijkstra.distances(g, 0);

        assertEquals(0.0, dist.get(0));
        assertEquals(3.0, dist.get(1));
        assertEquals(1.0, dist.get(2));
        assertEquals(8.0, dist.get(3));
        assertEquals(Double.POSITIVE_INFINITY, dist.get(4));
    }
}
