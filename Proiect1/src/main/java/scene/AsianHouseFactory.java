package scene;

public class AsianHouseFactory implements HouseFactory {
    @Override
    public House createHouse(String id, int x, int y, int width, int length) {
        return new House(id, x, y, width, length, "bamboo", "thatched roof");
    }
}
