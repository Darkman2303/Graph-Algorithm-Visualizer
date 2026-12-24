package algorithms;

import model.Graph;
import model.Vertex;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;


public class BFSTest {
    @Test
    void testBFS() {
        Graph graph = new Graph();
        graph.addVertex(); // 0
        graph.addVertex(); // 1
        graph.addVertex(); // 2
        graph.addVertex(); // 3
        graph.addVertex(); // 4
        graph.addEdge(0, 1, 1);
        graph.addEdge(1, 2, 1);
        graph.addEdge(2, 3, 1);
        for (Vertex v : BFS.bfs(graph, graph.getVertex(0))) {
            System.out.println(v.getId());
        }
        assertFalse(BFS.bfs(graph, graph.getVertex(0)).contains(graph.getVertex(4)));
    }
}
