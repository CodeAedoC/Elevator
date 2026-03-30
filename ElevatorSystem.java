import java.util.*;

public class ElevatorSystem {
    private static ElevatorSystem instance;
    private final List<Elevator> elevators;
    private final List<Floor> floors;

    private ElevatorSystem() {
        elevators = new ArrayList<>();
        floors = new ArrayList<>();
    }

    public static synchronized ElevatorSystem getInstance() {
        if (instance == null) {
            instance = new ElevatorSystem();
        }
        return instance;
    }

    public void initialize(int numElevators, int numFloors) {
        elevators.clear();
        floors.clear();
        for (int i = 0; i < numElevators; i++) {
            elevators.add(new Elevator(i, numFloors));
        }
        for (int i = 0; i < numFloors; i++) {
            floors.add(new Floor(i));
        }
    }

    public void requestElevator(int floor, Direction direction) {
        Elevator bestElevator = findBestElevator(floor, direction);
        if (bestElevator != null) {
            bestElevator.addStop(floor);
        }
    }

    private Elevator findBestElevator(int floor, Direction direction) {
        int minDistance = Integer.MAX_VALUE;
        Elevator bestElevator = null;

        for (Elevator elevator : elevators) {
            int distance = Math.abs(elevator.getCurrentFloor() - floor);
            boolean isMovingTowards = (elevator.getDirection() == Direction.UP && floor >= elevator.getCurrentFloor()) ||
                                      (elevator.getDirection() == Direction.DOWN && floor <= elevator.getCurrentFloor());
            
            if (elevator.getState() == ElevatorState.IDLE || isMovingTowards) {
                if (distance < minDistance) {
                    minDistance = distance;
                    bestElevator = elevator;
                }
            }
        }

        if (bestElevator == null && !elevators.isEmpty()) {
            bestElevator = elevators.get(0);
        }
        return bestElevator;
    }

    public void step() {
        for (Elevator elevator : elevators) {
            elevator.step();
        }
    }
    
    public void reset() {
        elevators.clear();
        floors.clear();
    }
}
