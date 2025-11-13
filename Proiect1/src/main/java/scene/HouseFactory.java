package scene;

public interface HouseFactory {
    House createHouse(String id, int x, int y, int width, int length);
}