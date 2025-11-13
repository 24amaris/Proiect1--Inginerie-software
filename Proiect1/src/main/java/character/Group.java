package character;

import board.Bounds;
import board.GameObject;
import java.util.ArrayList;
import java.util.List;

public class Group extends GameObject implements Movable {
    private List<Character> members;

    public Group(String id, int x, int y) {
        super(id, x, y, 0, 0);
        this.members = new ArrayList<>();
    }

    public void addMember(Character c) {
        members.add(c);
        recalculateSizeAndPosition();
    }

    private void recalculateSizeAndPosition() {
        int totalWidth = 0;
        int totalLength = 0;
        for (Character c : members) {
            totalWidth += c.getWidth();
            totalLength += c.getLength();
        }
        this.width = totalWidth;
        this.length = totalLength;
    }

    @Override
    public void moveTo(int x, int y) {
        this.x = x;
        this.y = y;
        for (Character c : members) {
            c.moveTo(x, y);
        }
    }

    @Override
    public void render() {
        System.out.println("Group [" + getId() + "] at (" + getX() + "," + getY() +
                "), size (" + getWidth() + "x" + getLength() + "), members:");
        for (Character c : members) {
            c.render();
        }
    }

    public Bounds getBoundsForGroup() {
        return new Bounds(getX(), getY(), getWidth(), getLength());
    }
}