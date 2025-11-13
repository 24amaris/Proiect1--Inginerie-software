package scene;

import board.GameObject;

public class House extends GameObject {
    private String material;
    private String roofType;

    public House(String id, int x, int y, int width, int length, String material, String roofType) {
        super(id, x, y, width, length);
        this.material = material;
        this.roofType = roofType;
    }
    @Override
    public void render() {
        System.out.println("House [" + getId() + "] at (" + getX() + "," + getY() +
                "), size (" + getWidth() + "x" + getLength() + "), material: " + material +
                ", roof: " + roofType);
    }
}
