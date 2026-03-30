public class HallButton implements Button {
    private final Direction direction;
    private final int floor;
    private boolean pressed;

    public HallButton(int floor, Direction direction) {
        this.floor = floor;
        this.direction = direction;
        this.pressed = false;
    }

    @Override
    public void press() {
        this.pressed = true;
        ElevatorSystem.getInstance().requestElevator(floor, direction);
    }

    @Override
    public boolean isPressed() {
        return pressed;
    }

    @Override
    public void reset() {
        this.pressed = false;
    }
    
    public int getFloor() {
        return floor;
    }
    
    public Direction getDirection() {
        return direction;
    }
}
