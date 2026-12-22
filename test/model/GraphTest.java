package model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class GraphTest {

    Graph graph;

    @BeforeEach
    void setUp() {
        graph = new Graph();
    }

    // ---------- VERTICES ----------

    @Test
    void testAddVertex() {
        graph.addVertex();
        graph.addVertex();
        graph.addVertex();
        graph.addVertex();

        assertEquals(4, graph.getVertexCount());
    }

    @Test
    void testRemoveVertex() {
        for (int i = 0; i < 4; i++) {
            graph.addVertex();
        }

        assertTrue(graph.removeVertex(3));
        assertEquals(3, graph.getVertexCount());
    }

    @Test
    void testRemoveNonExistingVertex() {
        assertFalse(graph.removeVertex(10));
    }

    @Test
    void testRemoveVertexAlsoRemovesItsEdges() {
        graph.addVertex();
        graph.addVertex();
        graph.addVertex();

        graph.addEdge(0, 1, 5);
        graph.addEdge(1, 2, 3);

        graph.removeVertex(1);

        assertEquals(0, graph.getEdgeCount());
    }

    // ---------- EDGES ----------

    @Test
    void testAddEdge() {
        graph.addVertex();
        graph.addVertex();
        graph.addVertex();

        graph.addEdge(0, 1, 5);
        graph.addEdge(1, 2, 3);
        graph.addEdge(0, 2, 1);

        assertEquals(3, graph.getEdgeCount());
    }

    @Test
    void testAddEdgeWithNonExistingVertex() {
        graph.addVertex();

        assertThrows(IllegalArgumentException.class,
                () -> graph.addEdge(0, 5, 10));
    }

    @Test
    void testRemoveEdge() {
        graph.addVertex();
        graph.addVertex();

        Edge edge = graph.addEdge(0, 1, 5);

        assertTrue(graph.removeEdge(edge.getId()));
        assertEquals(0, graph.getEdgeCount());
    }

    @Test
    void testRemoveNonExistingEdge() {
        assertFalse(graph.removeEdge(100));
    }

    @Test
    void testParallelEdges() {
        graph.addVertex();
        graph.addVertex();

        graph.addEdge(0, 1, 5);
        graph.addEdge(0, 1, 7);

        assertEquals(2, graph.getEdgeCount());
    }

    // ---------- ADJACENCY ----------

    @Test
    void testGetOutgoingEdges() {
        graph.addVertex();
        graph.addVertex();
        graph.addVertex();

        graph.addEdge(0, 1, 5);
        graph.addEdge(0, 2, 3);

        assertEquals(2, graph.getOutgoingEdges(0).size());
    }

    @Test
    void testGetNeighbors() {
        graph.addVertex();
        graph.addVertex();
        graph.addVertex();

        graph.addEdge(0, 1, 5);
        graph.addEdge(0, 2, 3);

        assertEquals(2, graph.getNeighbors(0).size());
    }

    @Test
    void testGetNeighborsWithParallelEdges() {
        graph.addVertex();
        graph.addVertex();

        graph.addEdge(0, 1, 5);
        graph.addEdge(0, 1, 7);

        assertEquals(1, graph.getNeighbors(0).size());
    }

    @Test
    void testGetNeighborsForNonExistingVertex() {
        assertThrows(IllegalArgumentException.class,
                () -> graph.getNeighbors(100));
    }

    @Test
    void testSelfLoop() {
        graph.addVertex();

        graph.addEdge(0, 0, 5);

        assertEquals(1, graph.getEdgeCount());
        assertEquals(1, graph.getNeighbors(0).size());
        assertEquals(0, graph.getNeighbors(0).get(0).getId());
    }

    // ---------- CLEAR ----------

    @Test
    void testClear() {
        graph.addVertex();
        graph.addVertex();
        graph.addEdge(0, 1, 5);

        graph.clear();

        assertEquals(0, graph.getVertexCount());
        assertEquals(0, graph.getEdgeCount());
    }
}