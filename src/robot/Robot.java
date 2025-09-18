package robot;
public class Robot extends AbstractRobot {
    public Robot(String name) {
        super(name);
    }
    public Robot(String name, int x, int y, Direction direction) {
        super(name);      
        this.x = x;       
        this.y = y;
        this.direction = direction;
    }
    @Override
    public void move(int steps) {
        x += direction.dx() * steps;
        y += direction.dy() * steps;
    }
    @Override
    public void turnLeft() {
        direction = direction.left();
    }
    @Override
    public void turnRight() {
        direction = direction.right();
    }
    @Override
    public Position getPosition() {
        return new Position(x, y, direction);
    }
    @Override
    public String toString() {
    return getPosition().toString();  
}
}
