package algorithms;

import model.Graph;
import model.Vertex;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class DFSTest {
    @Test
    public void visitsReachableVerticesInDepthOrder() {
        Graph graph = new Graph();
        graph.addVertex(); // 0
        graph.addVertex(); // 1
        graph.addVertex(); // 2
        graph.addVertex(); // 3
        graph.addVertex(); // 4
        graph.addEdge(0, 1, 1);
        graph.addEdge(1, 2, 1);
        graph.addEdge(2, 3, 1);
        List<Vertex> expected = List.of(
                graph.getVertex(0), graph.getVertex(1),
                graph.getVertex(2), graph.getVertex(3));

        assertEquals(expected, DFS.dfs(graph, 0));
    }
}
