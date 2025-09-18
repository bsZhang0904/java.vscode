package robot;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Turerobot extends Robot {
    private final boolean[][] visited;
    private final List<Position> path = new ArrayList<>();

    private final int offsetX;
    private final int offsetY;
    private final int width;
    private final int height;
    public Turerobot(String name, int x, int y, Direction dir,int width, 
    int height, int offsetX, int offsetY) {
        super(name, x, y, dir);  
        this.width   = width;
        this.height  = height;
        this.offsetX = offsetX;
        this.offsetY = offsetY;
        this.visited = new boolean[height][width];
        markandrecord(x, y);               // 记录起点
    }
    public Turerobot(String name, int mapWidth, int mapHeight) {
        this(name, 0, 0, Direction.NORTH,
            mapWidth, mapHeight, 10, 10);}
    private void mark(int x, int y) {
        int arrX = x + offsetX;
        int arrY = y + offsetY;
        if (arrX >= 0 && arrX < width && arrY >= 0 && arrY < height) {
            visited[arrY][arrX] = true;
        }
    }
    @Override
    public void move(int steps) {
        for (int i = 0; i < steps; i++) {
            super.move(1);        
            Position p = getPosition();
            mark(p.getX(), p.getY());
        }
    }
    @Override
    public void turnLeft()  { super.turnLeft();  }
    @Override
    public void turnRight() { super.turnRight(); }
    @Override
    public Position getPosition() { return super.getPosition(); }

    private void markandrecord(int x, int y) {
        int arrX = x + offsetX, arrY = y + offsetY;
        if (arrX >= 0 && arrX < width && arrY >= 0 && arrY < height)
            visited[arrY][arrX] = true;
        path.add(new Position(x, y, getPosition().getDirection()));
    }
    public void printPath() {
        for (int j = height - 1; j >= 0; j--) { 
            for (int i = 0; i < width; i++) {
                System.out.print(visited[j][i] ? '*' : '.');
            }
            System.out.println();
        }
    }
    public List<Position> getPath() {
        return Collections.unmodifiableList(path);
    }
    @Override
    public String toString() {
    StringBuilder sb = new StringBuilder();
    for (int i = 0; i < path.size(); i++) {
        sb.append(path.get(i));
        if (i != path.size() - 1) sb.append(" -> ");
    }
    return sb.toString();
    }
}