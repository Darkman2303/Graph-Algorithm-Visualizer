package model;

import java.util.*;

public class Graph {
    //Хранение вершин
    private final Map<Integer, Vertex> vertices = new LinkedHashMap<>();
    private int nextVertexId = 0;
    //Хранение рёбер
    private final Map<Integer, Edge> edges = new LinkedHashMap<>();
    private int nextEdgeId = 0;
    //Пути
    private final Map<Integer, List<Edge>> adjacencyList =  new LinkedHashMap<>();
    //ориентация
    private boolean isDirected;
    //Конструкторы
    public Graph(boolean directed) {
        isDirected = directed;
    }
    public Graph() {
        this(false);
    }
    //Методы вершин
    public Vertex addVertex() {
        Vertex v = new Vertex(nextVertexId);
        nextVertexId++;
        vertices.put(v.getId(), v);
        adjacencyList.put(v.getId(), new ArrayList<Edge>());
        return v;
    }
    public Vertex getVertex(int id) {
        return vertices.get(id);
    }
    public int getVertexCount() {
        return vertices.size();
    }
    //методы рёбер
    public Edge addEdge(int sourceId, int targetId,  double weight) {
        Vertex source = vertices.get(sourceId);
        Vertex target = vertices.get(targetId);
        if (source != null && target != null) {
            Edge e = new Edge(nextEdgeId, source, target, weight);
            edges.put(e.getId(), e);
            nextEdgeId++;
            addAdjacency(e);
            return e;
        }
        else throw new IllegalArgumentException("Vertex not found");
    }
    public Edge addEdge(int sourceId, int targetId) {
        return addEdge(sourceId, targetId, 1.0);
    }
    public Edge getEdge(int id) {
        return edges.get(id);
    }
    public int getEdgeCount() {
        return edges.size();
    }
    //узнаём ориентацию графа
    public boolean isDirected() {
        return isDirected;
    }
    public void convertToDirected(){
        if(isDirected) return;
        isDirected = true;
        List<Edge> edgeList = new ArrayList<>(edges.values());
        for (Edge e : edgeList) {
            if (e.getSource().equals(e.getTarget())) {
                continue;
            }
            addEdge(e.getTarget().getId(), e.getSource().getId(), e.getWeight());
        }
        rebuildAdjacency();
    }
    public void convertToUndirected(MergeStrategy strategy) {
        if (!isDirected) return;

        switch (strategy) {
            case MAX, MIN -> {
                throw new UnsupportedOperationException(
                        "Strategy not implemented yet");
            }
            case KEEP_ALL -> {
                isDirected = false;
                rebuildAdjacency();
            }
        }
    }
    //Методы путей
    private void addAdjacency(Edge e) {
        adjacencyList.get(e.getSource().getId()).add(e);
        if (!isDirected && e.getSource() != e.getTarget()) {
            adjacencyList.get(e.getTarget().getId()).add(e);
        }
    }
    public final List<Edge> getOutgoingEdges(int vertexId) {
        if(!vertices.containsKey(vertexId))
            throw new IllegalArgumentException("Vertex not found");
        return List.copyOf(adjacencyList.get(vertexId));
    }
    //Удаление рёбра
    public boolean removeEdge(int edgeId) {
        Edge e = edges.get(edgeId);
        if (e == null) { return false; }
        edges.remove(edgeId);
        removeAdjacency(e);
        return true;
    }
    private void removeAdjacency(Edge e) {
        adjacencyList.get(e.getSource().getId()).remove(e);
        if (!isDirected && e.getSource() != e.getTarget()) {
            adjacencyList.get(e.getTarget().getId()).remove(e);
        }
    }
    //Удаление вершины
    public boolean removeVertex(int vertexId) {
        Vertex v = vertices.get(vertexId);
        if (v == null) {
            return false;
        }
        List<Edge> edgeList = new ArrayList<>(edges.values());
        for (Edge e : edgeList) {
            if (e.getSource() == v || e.getTarget() == v) {
                removeEdge(e.getId());
            }
        }
        adjacencyList.remove(vertexId);
        vertices.remove(vertexId);
        return true;
    }
    private void rebuildAdjacency() {
        for (List<Edge> list : adjacencyList.values()) {
            list.clear();
        }

        for (Edge e : edges.values()) {
            addAdjacency(e);
        }
    }
    //другие методы
    public List<Vertex> getVertices() {
        return new ArrayList<>(vertices.values());
    }
    public List<Edge> getEdges() {
        return new ArrayList<>(edges.values());
    }
    public List<Vertex> getNeighbors(int vertexId) {
        Vertex v = vertices.get(vertexId);
        if (v == null) {
            throw new IllegalArgumentException("Vertex not found");
        }
        Set<Vertex> neighbors = new LinkedHashSet<>();
        for (Edge e : adjacencyList.get(vertexId)) {
            neighbors.add(e.getOther(v));
        }
        return new ArrayList<>(neighbors);
    }
    public void clear(){
        vertices.clear();
        adjacencyList.clear();
        edges.clear();
        nextEdgeId = 0;
        nextVertexId = 0;
    }
}
