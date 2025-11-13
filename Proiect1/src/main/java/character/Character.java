package character;

import board.GameObject;

public abstract class Character extends GameObject implements Movable {
    private int age;
    private String type;
    private int sizeWidth;
    private int sizeLength;
    private String abilities;

    public Character(String id, int x, int y, int width, int length,
                     int age, String type, String abilities) {
        super(id, x, y, width, length);
        this.age = age;
        this.type = type;
        this.sizeWidth = width;
        this.sizeLength = length;
        this.abilities = abilities;
    }

    @Override
    public void moveTo(int x, int y) {

        this.x = x;
        this.y = y;
    }

    @Override
    public void render() {
        System.out.println(type + " [" + getId() + "] at (" + getX() + "," + getY() +
                "), size (" + getWidth() + "x" + getLength() + "), age " + age +
                ", abilities: " + abilities);
    }
}