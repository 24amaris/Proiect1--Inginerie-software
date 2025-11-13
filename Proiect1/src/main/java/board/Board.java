package board;

import render.RenderStrategy;

import java.util.ArrayList;
import java.util.List;

public class Board {
    private static Board instance;

    private int width;
    private int length;
    private List<GameObject> objects;

    private Board(int width, int length) {
        this.width = width;
        this.length = length;
        this.objects = new ArrayList<>();
    }

    public static Board getInstance(int width, int length) {
        if (instance == null) {
            instance = new Board(width, length);
        }
        return instance;
    }

    public int getWidth() { return width; }
    public int getLength() { return length; }

    public boolean addObject(GameObject obj) {
        if (isPositionFree(obj.getBounds())) {
            objects.add(obj);
            return true;
        } else {
            System.out.println("Nu se poate adăuga obiectul " + obj.getId() + ": poziţie ocupată");
            return false;
        }
    }

    private boolean isPositionFree(Bounds bounds) {
        for (GameObject existing : objects) {
            if (existing.getBounds().intersects(bounds)) {
                return false;
            }
        }
        return true;
    }

    public void render(RenderStrategy strategy) {
        strategy.render(this, objects);
    }

    public List<GameObject> getObjects() {
        return new ArrayList<>(objects);
    }
}