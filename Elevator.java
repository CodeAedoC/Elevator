import java.util.*;

public class Elevator {
    private final int id;
    private int currentFloor;
    private Direction direction;
    private ElevatorState state;
    private final Door door;
    private final Display display;
    private final List<ElevatorButton> buttons;
    private final TreeSet<Integer> upStops;
    private final TreeSet<Integer> downStops;

    public Elevator(int id, int totalFloors) {
        this.id = id;
        this.currentFloor = 0;
        this.direction = Direction.NONE;
        this.state = ElevatorState.IDLE;
        this.door = new Door();
        this.display = new Display();
        this.buttons = new ArrayList<>();
        this.upStops = new TreeSet<>();
        this.downStops = new TreeSet<>(Collections.reverseOrder());

        for (int i = 0; i < totalFloors; i++) {
            buttons.add(new ElevatorButton(i, this));
        }
    }

    public void addStop(int floor) {
        if (floor > currentFloor) {
            upStops.add(floor);
            if (state == ElevatorState.IDLE) {
                direction = Direction.UP;
                state = ElevatorState.MOVING;
            }
        } else if (floor < currentFloor) {
            downStops.add(floor);
            if (state == ElevatorState.IDLE) {
                direction = Direction.DOWN;
                state = ElevatorState.MOVING;
            }
        } else if (floor == currentFloor) {
            if (state == ElevatorState.IDLE || state == ElevatorState.STOPPED) {
                 openDoors();
            }
        }
        updateDisplay();
    }

    public void pressButton(int floor) {
        if (floor >= 0 && floor < buttons.size()) {
            buttons.get(floor).press();
        }
    }

    public void step() {
        if (state == ElevatorState.IDLE) return;
        
        if (state == ElevatorState.STOPPED) {
            closeDoors();
            updateDirection();
            if (state != ElevatorState.IDLE) {
                state = ElevatorState.MOVING;
            }
            return;
        }

        if (direction == Direction.UP) {
            currentFloor++;
            if (upStops.contains(currentFloor)) {
                upStops.remove(currentFloor);
                openDoors();
                buttons.get(currentFloor).reset();
            }
        } else if (direction == Direction.DOWN) {
            currentFloor--;
            if (downStops.contains(currentFloor)) {
                downStops.remove(currentFloor);
                openDoors();
                buttons.get(currentFloor).reset();
            }
        }
        updateDisplay();
    }

    private void openDoors() {
        state = ElevatorState.STOPPED;
        door.open();
    }

    private void closeDoors() {
        door.close();
    }

    private void updateDirection() {
        if (direction == Direction.UP) {
            if (upStops.isEmpty()) {
                if (downStops.isEmpty()) {
                    direction = Direction.NONE;
                    state = ElevatorState.IDLE;
                } else {
                    direction = Direction.DOWN;
                }
            }
        } else if (direction == Direction.DOWN) {
            if (downStops.isEmpty()) {
                if (upStops.isEmpty()) {
                    direction = Direction.NONE;
                    state = ElevatorState.IDLE;
                } else {
                    direction = Direction.UP;
                }
            }
        }
    }

    private void updateDisplay() {
        display.update(currentFloor, direction);
    }

    public int getId() { return id; }
    public int getCurrentFloor() { return currentFloor; }
    public Direction getDirection() { return direction; }
    public ElevatorState getState() { return state; }
}
