package robot;

public abstract class AbstractRobot {
    protected String name;
    protected int x;
    protected int y;
    protected Direction direction;
    public AbstractRobot(String name) {
        this.name = name;
        this.x = 0;
        this.y = 0;
        this.direction = Direction.NORTH;
    }
    public abstract void move(int steps);
    public abstract void turnLeft();
    public abstract void turnRight();
    public abstract Position getPosition();
    
}
