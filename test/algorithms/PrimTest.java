package algorithms;

import model.Edge;
import model.Graph;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class PrimTest {
    @Test
    void testPrim() {
        Graph g = new Graph();
        for (int i = 0; i < 4; i++) g.addVertex();
        g.addEdge(0, 1, 3);
        g.addEdge(0, 2, 5);
        g.addEdge(1, 2, 1);
        g.addEdge(1, 3, 6);
        g.addEdge(2, 3, 2);

        var tree = Prim.spanningTree(g, 0);

        assertEquals(3, tree.size());
        assertEquals(6.0, tree.stream().mapToDouble(Edge::getWeight).sum());
    }
    @Test
    void disconnectedGraphGivesPartialTree() {
        Graph g = new Graph();
        for (int i = 0; i < 3; i++) g.addVertex();
        g.addEdge(0, 1, 4);   // вершина 2 ни с кем не соединена

        assertEquals(1, Prim.spanningTree(g, 0).size());
    }

    @Test
    void directedGraphIsRejected() {
        Graph g = new Graph(true);
        g.addVertex();

        assertThrows(IllegalArgumentException.class,
                () -> Prim.spanningTree(g, 0));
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

        var tree = Prim.spanningTree(g, 0, 2);

        assertEquals(3, tree.size());
        assertEquals(7.0, tree.stream().mapToDouble(Edge::getWeight).sum());
    }
}
