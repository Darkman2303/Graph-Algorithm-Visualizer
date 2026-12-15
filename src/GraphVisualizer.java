import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class GraphVisualizer extends JPanel {
    private Graph graph;
    private ArrayList<Integer> path;
    private Vertex draggedVertex = null;

    public GraphVisualizer(Graph graph) {
        this.graph = graph;
        setupAnimation();
        // Слушатель кликов
        this.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mousePressed(java.awt.event.MouseEvent e) {
                for (Vertex v : graph.getVertices()) {
                    // Проверяем, попал ли клик в круг (радиус примерно 15)
                    double dist = Math.sqrt(Math.pow(v.getX() + 12 - e.getX(), 2) +
                            Math.pow(v.getY() + 12 - e.getY(), 2));
                    if (dist < 20) {
                        draggedVertex = v;
                        break;
                    }
                }
            }

            @Override
            public void mouseReleased(java.awt.event.MouseEvent e) {
                if (draggedVertex != null) {
                    draggedVertex.setFixed(true);
                }
                draggedVertex = null;
            }
        });

        // Слушатель движения
        this.addMouseMotionListener(new java.awt.event.MouseMotionAdapter() {
            @Override
            public void mouseDragged(java.awt.event.MouseEvent e) {
                if (draggedVertex != null) {
                    draggedVertex.setX(e.getX() - 12);
                    draggedVertex.setY(e.getY() - 12);
                    repaint();
                }
            }
        });
    }

    public void paintPath(ArrayList<Integer> path) {
        this.path = path;
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        Vertex[] nodes = graph.getVertices();

        // 1. РИСУЕМ ВСЕ РЕБРА (обычные)
        for (int i = 0; i < graph.getV(); i++) {
            for (int j = 0; j < graph.getV(); j++) {
                if (graph.hasEdge(i, j)) {
                    drawEdge(g2d, nodes[i], nodes[j], graph.getWeight(i, j), Color.LIGHT_GRAY, 1);
                }
            }
        }

        // 2. РИСУЕМ ПУТЬ ПОВЕРХ (если он есть)
        if (path != null && path.size() > 1) {
            for (int k = 0; k < path.size() - 1; k++) {
                int u = path.get(k);
                int v = path.get(k + 1);
                drawEdge(g2d, nodes[u], nodes[v], null, Color.RED, 3);
            }
        }

        // 3. РИСУЕМ УЗЛЫ
        for (Vertex v : nodes) {
            boolean isKeyNode = (path != null && path.contains(v.getId()));
            if (path != null && path.contains(v.getId())) {
                g2d.setColor(Color.RED); // Или оставить v.getColor(), если хочешь сохранить раскраску в пути
            } else {
                g2d.setColor(v.getColor()); // Здесь будет либо White (по умолчанию), либо цвет из палитры
            }
            g2d.fillOval(v.getX(), v.getY(), 25, 25);
            g2d.setColor(Color.BLACK);
            g2d.drawOval(v.getX(), v.getY(), 25, 25);
            g2d.drawString(String.valueOf(v.getId()), v.getX() + 8, v.getY() + 17);
        }
    }

    private void drawEdge(Graphics2D g2d, Vertex v1, Vertex v2, Double weight, Color color, int thickness) {
        g2d.setColor(color);
        g2d.setStroke(new BasicStroke(thickness));
        int x1 = v1.getX() + 12;
        int y1 = v1.getY() + 12;
        int x2 = v2.getX() + 12;
        int y2 = v2.getY() + 12;
        g2d.drawLine(x1, y1, x2, y2);

        if (weight != null) { // Рисуем вес только для обычных ребер, чтобы не загромождать
            g2d.setStroke(new BasicStroke(1));
            String wStr = weight.toString();
            int mx = (x1 + x2) / 2;
            int my = (y1 + y2) / 2;
            g2d.setColor(Color.WHITE);
            g2d.fillRect(mx - 2, my - 12, g2d.getFontMetrics().stringWidth(wStr) + 4, 15);
            g2d.setColor(Color.BLUE); // Сделаем веса синими для отличия от ID
            g2d.drawString(wStr, mx, my);
        }
    }

    private void setupAnimation() {
        // Таймер будет срабатывать каждые 20 мс (50 кадров в секунду)
        Timer timer = new Timer(20, e -> {
            applyForces();
            repaint();
        });
        timer.start();
    }

    private void applyForces() {
        Vertex[] nodes = graph.getVertices();
        double k = 150.0; // Идеальное расстояние между узлами
        double repulsionStrength = 5000.0; // Сила отталкивания
        double attractionStrength = 0.05;  // Сила притяжения (пружины)

        // Массивы для хранения накопленных сил
        double[] dx = new double[nodes.length];
        double[] dy = new double[nodes.length];

        for (int i = 0; i < nodes.length; i++) {
            for (int j = 0; j < nodes.length; j++) {
                if (i == j) continue;

                double diffX = nodes[i].getX() - nodes[j].getX();
                double diffY = nodes[i].getY() - nodes[j].getY();
                double distSq = diffX * diffX + diffY * diffY + 0.01;
                double dist = Math.sqrt(distSq);

                // 1. Отталкивание (все вершины от всех)
                double force = repulsionStrength / distSq;
                dx[i] += (diffX / dist) * force;
                dy[i] += (diffY / dist) * force;
            }
        }

        // 2. Притяжение (только по существующим ребрам)
        for (int i = 0; i < nodes.length; i++) {
            for (int j = 0; j < nodes.length; j++) {
                if (graph.hasEdge(i, j)) {
                    double diffX = nodes[i].getX() - nodes[j].getX();
                    double diffY = nodes[i].getY() - nodes[j].getY();
                    double dist = Math.sqrt(diffX * diffX + diffY * diffY) + 0.01;

                    double force = attractionStrength * (dist - k);
                    dx[i] -= (diffX / dist) * force;
                    dy[i] -= (diffY / dist) * force;

                    dx[j] += (diffX / dist) * force;
                    dy[j] += (diffY / dist) * force;
                }
            }
        }

        // Применяем изменения и удерживаем в границах окна
        for (int i = 0; i < nodes.length; i++) {
            if (nodes[i] == draggedVertex || nodes[i].isFixed()) {
                continue;
            }
            int newX = (int) (nodes[i].getX() + dx[i]);
            int newY = (int) (nodes[i].getY() + dy[i]);

            // Ограничиваем, чтобы не улетали за края (например, 800x600)
            nodes[i].setX(Math.max(20, Math.min(getWidth() - 25, newX)));
            nodes[i].setY(Math.max(20, Math.min(getHeight() - 25, newY)));
        }
    }
}