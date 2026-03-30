public class Display {
    private int floor;
    private Direction direction;

    public Display() {
        this.floor = 0;
        this.direction = Direction.NONE;
    }

    public void update(int floor, Direction direction) {
        this.floor = floor;
        this.direction = direction;
    }
    
    public int getFloor() { return floor; }
    public Direction getDirection() { return direction; }
}
