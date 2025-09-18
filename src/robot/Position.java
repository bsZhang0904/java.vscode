package robot;

public class Position {
    private final int x;
    private final int y;
    private final Direction direction;
    public Position(int x, int y, Direction direction) {
        this.x = x;
        this.y = y;
        this.direction = direction;
    }
    public int getX() { return x; }
    public int getY() { return y; }
    public Direction getDirection() { return direction; }
    @Override
    public String toString() {
        return String.format("(%d,%d) %s", x, y, direction);
    }
}
