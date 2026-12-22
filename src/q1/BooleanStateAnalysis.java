package q1;

import java.util.List;

/**
 * Q1: Boolean-state analysis and a simple explicit state machine.
 */
public class BooleanStateAnalysis {
    enum State {
        IDLE, MOVING, DOOR_OPEN, EMERGENCY, MAINTENANCE
    }

    enum Event {
        FLOOR_REQUEST, DESTINATION_REACHED, DOOR_CLOSED,
        EMERGENCY_PRESSED, EMERGENCY_RESET,
        MAINTENANCE_STARTED, MAINTENANCE_COMPLETED
    }

    static State transition(State current, Event event) {
        return switch (current) {
            case IDLE -> switch (event) {
                case FLOOR_REQUEST -> State.MOVING;
                case EMERGENCY_PRESSED -> State.EMERGENCY;
                case MAINTENANCE_STARTED -> State.MAINTENANCE;
                default -> current;
            };
            case MOVING -> switch (event) {
                case DESTINATION_REACHED -> State.DOOR_OPEN;
                case EMERGENCY_PRESSED -> State.EMERGENCY;
                default -> current;
            };
            case DOOR_OPEN -> switch (event) {
                case DOOR_CLOSED -> State.IDLE;
                case EMERGENCY_PRESSED -> State.EMERGENCY;
                default -> current;
            };
            case EMERGENCY -> event == Event.EMERGENCY_RESET
                    ? State.IDLE : current;
            case MAINTENANCE -> event == Event.MAINTENANCE_COMPLETED
                    ? State.IDLE : current;
        };
    }

    static void printAllBooleanCombinations() {
        System.out.println("Moving DoorOpen Emergency Maintenance | Classification");
        for (int bits = 0; bits < 16; bits++) {
            boolean moving = (bits & 8) != 0;
            boolean doorOpen = (bits & 4) != 0;
            boolean emergency = (bits & 2) != 0;
            boolean maintenance = (bits & 1) != 0;

            // Simplified model: exactly one operating mode, or all flags false (idle).
            boolean valid =
                    !(moving && doorOpen)
                    && Integer.bitCount(bits) <= 1;

            String classification;
            if (valid && bits == 0) classification = "VALID - IDLE";
            else if (valid && moving) classification = "VALID - MOVING";
            else if (valid && doorOpen) classification = "VALID - DOOR OPEN";
            else if (valid && emergency) classification = "VALID - EMERGENCY";
            else if (valid && maintenance) classification = "VALID - MAINTENANCE";
            else classification = "INVALID";

            System.out.printf("%-6s %-8s %-9s %-11s | %s%n",
                    moving, doorOpen, emergency, maintenance, classification);
        }
    }

    public static void main(String[] args) {
        System.out.println("Four Boolean flags give 2^4 = 16 combinations.\n");
        printAllBooleanCombinations();

        System.out.println("\nState transition examples:");
        List<Event> events = List.of(
                Event.FLOOR_REQUEST,
                Event.DESTINATION_REACHED,
                Event.DOOR_CLOSED,
                Event.EMERGENCY_PRESSED,
                Event.EMERGENCY_RESET
        );

        State state = State.IDLE;
        for (Event event : events) {
            State next = transition(state, event);
            System.out.println(state + " --" + event + "--> " + next);
            state = next;
        }
    }
}
