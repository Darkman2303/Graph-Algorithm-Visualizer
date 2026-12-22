package model;

import java.util.Objects;

public class Edge {
   private final int id;
   private final Vertex source;
   private final Vertex target;
   private double weight;

   public Edge(int id, Vertex source, Vertex target, double weight) {
       this.id = id;
       this.source = Objects.requireNonNull(source, "Illegal argument 'source'.");
       this.target = Objects.requireNonNull(target, "Illegal argument 'target'.");
       setWeight(weight);
   }
   public Edge(int id, Vertex source, Vertex target) {
       this (id, source, target, 1.0);
   }
   public int getId() {
       return id;
   }
   public Vertex getSource() {
       return source;
   }
   public Vertex getTarget() {
       return target;
   }
   public double getWeight() {
       return weight;
   }
   public void setWeight(double weight) {
       if (!Double.isFinite(weight)) {
           throw new IllegalArgumentException("Invalid edge weight");
       }
       this.weight = weight;
   }
   public Vertex getOther(Vertex vertex) {
       if (vertex == source) {
           return target;
       }
       if (vertex == target) {
           return source;
       }
       throw  new IllegalArgumentException("Vertex is not part of this edge!");
   }
}
