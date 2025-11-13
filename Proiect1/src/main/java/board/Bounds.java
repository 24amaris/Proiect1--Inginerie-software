package board;

public class Bounds {
    private int x;
    private int y;
    private int width;
    private int length;

    public Bounds(int x, int y, int width, int length) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.length = length;
    }
    public int getX() { return x; }
    public int getY() { return y; }
    public int getWidth() { return width; }
    public int getLength() { return length; }

    public boolean intersects(Bounds other) {
        return false;
    }
}