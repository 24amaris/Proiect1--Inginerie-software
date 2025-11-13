package render;

import board.Board;
import board.GameObject;
import java.util.List;

public class TextRenderStrategy implements RenderStrategy {
    @Override
    public void render(Board board, List<GameObject> objects) {
        System.out.println("Board size: " + board.getWidth() + "x" + board.getLength());
        System.out.println("Objects on board:");
        for (GameObject obj : objects) {
            obj.render();
        }
    }
}
