
import java.io.FileNotFoundException;


public class Main {
    public static void main(String[] args) throws FileNotFoundException {

        Graph graph = Graph.loadFromFile("graph_data.txt", false);

        long start = System.nanoTime();
        double fLength = GraphAlgorithms.floyLength(graph, 1, 99);
        long end = System.nanoTime();

        long start1 = System.nanoTime();
        double dijkstraLength = GraphAlgorithms.dijkstraLength(graph, 1, 99);
        long end1 = System.nanoTime();

        long start2 = System.nanoTime();
        double ford_bellman = GraphAlgorithms.bellmanFordLength(graph, 1, 99);
        long end2 = System.nanoTime();

        System.out.println("\nПуть по алгоритму Флойд занимает: " + fLength + " время работы занимал: " + (end - start) + " нс.");
        System.out.println("\nПуть по алгоритму Декстры занимает: " + dijkstraLength + " время работы занимал: " + (end1 - start1) + " нс.");
        System.out.println("\nПуть по алгоритму Форда Беллмана занимает:" + ford_bellman + " время работы занимал: " + (end2 - start2)+ " нс.");


    }
}