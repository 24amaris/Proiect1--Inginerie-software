package render;

import board.Board;
import board.GameObject;
import java.util.List;

public interface RenderStrategy {
    void render(Board board, List<GameObject> objects);
}