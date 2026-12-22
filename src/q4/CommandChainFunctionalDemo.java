package q4;

import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

/**
 * Q4: Command, Chain of Responsibility and Java functional interfaces.
 */
public class CommandChainFunctionalDemo {

    // Command pattern
    interface Command {
        void execute();
    }

    static class MoveToFloorCommand implements Command {
        private final int floor;

        MoveToFloorCommand(int floor) {
            this.floor = floor;
        }

        @Override
        public void execute() {
            System.out.println("Command: moving to floor " + floor);
        }
    }

    static class EmergencyStopCommand implements Command {
        @Override
        public void execute() {
            System.out.println("Command: elevator stopped for emergency");
        }
    }

    // Chain of Responsibility
    static abstract class RequestHandler {
        private RequestHandler next;

        public RequestHandler setNext(RequestHandler next) {
            this.next = next;
            return next;
        }

        public final void handle(String request) {
            if (!process(request) && next != null) {
                next.handle(request);
            }
        }

        protected abstract boolean process(String request);
    }

    static class FloorRequestHandler extends RequestHandler {
        @Override
        protected boolean process(String request) {
            if (request.startsWith("FLOOR:")) {
                System.out.println("Chain: accepted " + request);
                return true;
            }
            return false;
        }
    }

    static class EmergencyRequestHandler extends RequestHandler {
        @Override
        protected boolean process(String request) {
            if (request.equals("EMERGENCY")) {
                System.out.println("Chain: emergency handler activated");
                return true;
            }
            return false;
        }
    }

    static class FallbackHandler extends RequestHandler {
        @Override
        protected boolean process(String request) {
            System.out.println("Chain: unsupported request - " + request);
            return true;
        }
    }

    public static void main(String[] args) {
        System.out.println("=== Command ===");
        Command move = new MoveToFloorCommand(4);
        Command stop = new EmergencyStopCommand();
        move.execute();
        stop.execute();

        System.out.println("\n=== Chain of Responsibility ===");
        RequestHandler floor = new FloorRequestHandler();
        RequestHandler emergency = new EmergencyRequestHandler();
        RequestHandler fallback = new FallbackHandler();
        floor.setNext(emergency).setNext(fallback);

        floor.handle("FLOOR:4");
        floor.handle("EMERGENCY");
        floor.handle("UNKNOWN");

        System.out.println("\n=== Functional interfaces ===");
        Predicate<Integer> validFloor = f -> f >= 1 && f <= 10;
        Function<Integer, String> toMessage = f -> "Request for floor " + f;
        Consumer<String> display = System.out::println;
        Supplier<Integer> nextRequestedFloor = () -> 7;

        int floorNumber = nextRequestedFloor.get();
        if (validFloor.test(floorNumber)) {
            display.accept(toMessage.apply(floorNumber));
        } else {
            display.accept("Invalid floor");
        }
    }
}
