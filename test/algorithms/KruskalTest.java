package algorithms;

import model.Edge;
import model.Graph;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class KruskalTest {
    @Test
    void sameWeightAsPrim() {
        Graph g = new Graph();
        for (int i = 0; i < 4; i++) g.addVertex();
        g.addEdge(0, 1, 3);
        g.addEdge(0, 2, 5);
        g.addEdge(1, 2, 1);
        g.addEdge(1, 3, 6);
        g.addEdge(2, 3, 2);

        var kruskal = Kruskal.spanningTree(g);
        var prim = Prim.spanningTree(g, 0);

        assertEquals(3, kruskal.size());
        assertEquals(
                prim.stream().mapToDouble(Edge::getWeight).sum(),
                kruskal.stream().mapToDouble(Edge::getWeight).sum());
        assertEquals(6.0,
                kruskal.stream().mapToDouble(Edge::getWeight).sum());
    }
    @Test
    void respectsDegreeLimit() {
        Graph g = new Graph();
        for (int i = 0; i < 4; i++) g.addVertex();
        g.addEdge(0, 1, 1);
        g.addEdge(0, 2, 1);
        g.addEdge(0, 3, 1);
        g.addEdge(1, 2, 5);
        g.addEdge(2, 3, 5);

        var tree = Kruskal.spanningTree(g, 2);

        assertEquals(3, tree.size());
        assertEquals(7.0, tree.stream().mapToDouble(Edge::getWeight).sum());
    }
}