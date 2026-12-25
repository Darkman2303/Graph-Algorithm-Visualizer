package ui;

import java.util.HashMap;
import java.util.Map;

public class GraphLayout {
    public record Point(double x, double y) {}

    private final Map<Integer, Point> points = new HashMap<>();

    public void set(int vertexId, double x, double y) {
        points.put(vertexId, new Point(x, y));
    }

    public Point get(int vertexId) {
        return points.get(vertexId);
    }

    public void remove(int vertexId) {
        points.remove(vertexId);
    }

    public double distance(int a, int b) {
        Point p = get(a), q = get(b);
        return Math.hypot(p.x() - q.x(), p.y() - q.y());
    }
    public void clear() {
        points.clear();
    }
}
