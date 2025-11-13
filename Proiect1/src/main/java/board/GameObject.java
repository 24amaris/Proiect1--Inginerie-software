package board;

public abstract class GameObject {
    private String id;
    protected int x;
    protected int y;
    protected int width;
    protected int length;

    public GameObject(String id, int x, int y, int width, int length) {
        this.id = id;
        this.x = x;
        this.y = y;
        this.width = width;
        this.length = length;
    }
    public String getId() { return id; }
    public int getX() { return x; }
    public int getY() { return y; }
    public int getWidth() { return width; }
    public int getLength() { return length; }

    public Bounds getBounds() {
        return new Bounds(x, y, width, length);
    }
    public abstract void render();
}