# Elevator System Design

## Class Diagram

```mermaid
classDiagram
    class ElevatorSystem {
        -List~Elevator~ elevators
        -List~Floor~ floors
        +getInstance() ElevatorSystem
        +initialize(int numElevators, int numFloors)
        +requestElevator(int floor, Direction direction)
        +step()
    }

    class Elevator {
        -int id
        -int currentFloor
        -Direction direction
        -ElevatorState state
        -Door door
        -Display display
        -List~ElevatorButton~ buttons
        -TreeSet~Integer~ upStops
        -TreeSet~Integer~ downStops
        +addStop(int floor)
        +pressButton(int floor)
        +step()
    }

    class Floor {
        -int level
        -HallButton upButton
        -HallButton downButton
        -Display display
        +pressUp()
        +pressDown()
    }

    class Door {
        -boolean isOpen
        +open()
        +close()
    }

    class Display {
        -int floor
        -Direction direction
        +update(int floor, Direction direction)
    }

    class Button {
        <<interface>>
        +press()
        +isPressed() boolean
        +reset()
    }

    class HallButton {
        -Direction direction
        -int floor
        -boolean pressed
        +press()
        +isPressed() boolean
        +reset()
    }

    class ElevatorButton {
        -int destinationFloor
        -boolean pressed
        +press()
        +isPressed() boolean
        +reset()
    }

    class Direction {
        <<enumeration>>
        UP
        DOWN
        NONE
    }

    class ElevatorState {
        <<enumeration>>
        IDLE
        MOVING
        STOPPED
    }

    ElevatorSystem "1" *-- "*" Elevator : has
    ElevatorSystem "1" *-- "*" Floor : has
    Elevator "1" *-- "1" Door : has
    Elevator "1" *-- "1" Display : has
    Elevator "1" *-- "*" ElevatorButton : has
    Floor "1" *-- "2" HallButton : has
    Floor "1" *-- "1" Display : has
    Button <|.. HallButton
    Button <|.. ElevatorButton
```
