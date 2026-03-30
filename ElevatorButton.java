public class ElevatorButton implements Button {
    private final int destinationFloor;
    private boolean pressed;
    private final Elevator elevator;

    public ElevatorButton(int destinationFloor, Elevator elevator) {
        this.destinationFloor = destinationFloor;
        this.elevator = elevator;
        this.pressed = false;
    }

    @Override
    public void press() {
        this.pressed = true;
        elevator.addStop(destinationFloor);
    }

    @Override
    public boolean isPressed() {
        return pressed;
    }

    @Override
    public void reset() {
        this.pressed = false;
    }
}
