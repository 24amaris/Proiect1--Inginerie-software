package command;

import character.Movable;
import board.Board;
import board.Bounds;

public class MoveCommand implements Command {
    private Movable target;
    private int newX;
    private int newY;
    private int oldX;
    private int oldY;

    public MoveCommand(Movable target, int newX, int newY) {
        this.target = target;
        this.newX = newX;
        this.newY = newY;
    }

    @Override
    public void execute() {
    }

    @Override
    public void undo() {
    }
}