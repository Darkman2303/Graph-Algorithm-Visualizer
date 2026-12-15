import java.awt.*;

public class Vertex {
    int id;
    int x, y;
    private boolean isFixed = false;
    Color color = Color.WHITE;
    private int colorIndex = -1;

    public Vertex(int id, int x, int y, boolean fixed) {
        this.id = id;
        this.x = x;
        this.y = y;
        this.isFixed = fixed;
    }
    Vertex(int id) {
        this.id = id;
    }
    Vertex(int id, int x, int y) {
        this.id = id;
        this.x = x;
        this.y = y;
    }
    public int getId() {
        return id;
    }
    public int getX() {
        return x;
    }
    public int getY() {
        return y;
    }
    public void setX(int x) {
        this.x = x;
    }
    public void setY(int y) {
        this.y = y;
    }
    public boolean isFixed() { return isFixed; }
    public void setFixed(boolean fixed) { isFixed = fixed; }
    public Color getColor() { return color; }
    public void setColor(Color color) { this.color = color; }
    public int getColorIndex() { return colorIndex; }
    public void setColorIndex(int colorIndex) { this.colorIndex = colorIndex; }
}
