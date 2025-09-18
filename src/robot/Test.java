package robot;

public class Test {
    public static void main(String[] args) {
        Turerobot r = new Turerobot("Alice", 21, 21);
        r.move(3);      // 北 3
        r.turnRight();
        r.move(2);      // 东 2
        System.out.println(r.getPosition()); 
        r.printPath(); 
    }
    
}
