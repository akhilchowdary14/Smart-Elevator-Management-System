package q2;

/**
 * Q2: Demonstrates Strategy, Template Method and a sealed-state switch.
 */
public class ElevatorControlDemo {

    // 1. Strategy: movement algorithm can be selected at runtime.
    interface MovementStrategy {
        void move();
    }

    static class NormalMovement implements MovementStrategy {
        public void move() {
            System.out.println("Strategy: moving at normal speed");
        }
    }

    static class ExpressMovement implements MovementStrategy {
        public void move() {
            System.out.println("Strategy: moving using express mode");
        }
    }

    static class Elevator {
        private MovementStrategy strategy;

        Elevator(MovementStrategy strategy) {
            this.strategy = strategy;
        }

        void setStrategy(MovementStrategy strategy) {
            this.strategy = strategy;
        }

        void operate() {
            strategy.move();
        }
    }

    // 2. Template Method: superclass fixes the order of steps.
    abstract static class ElevatorProcedure {
        public final void operate() {
            checkRequest();
            move();
            openDoor();
        }

        private void checkRequest() {
            System.out.println("Template: checking request");
        }

        protected abstract void move();

        private void openDoor() {
            System.out.println("Template: opening door");
        }
    }

    static class StandardProcedure extends ElevatorProcedure {
        @Override
        protected void move() {
            System.out.println("Template: moving to requested floor");
        }
    }

    // 3. Sealed hierarchy: only the permitted state types can implement this interface.
    sealed interface State permits Idle, Moving, Emergency {}
    static final class Idle implements State {}
    static final class Moving implements State {}
    static final class Emergency implements State {}

    static void showState(State state) {
        switch (state) {
            case Idle ignored -> System.out.println("Sealed switch: elevator is idle");
            case Moving ignored -> System.out.println("Sealed switch: elevator is moving");
            case Emergency ignored -> System.out.println("Sealed switch: emergency mode");
        }
    }

    public static void main(String[] args) {
        System.out.println("=== Strategy ===");
        Elevator elevator = new Elevator(new NormalMovement());
        elevator.operate();
        elevator.setStrategy(new ExpressMovement());
        elevator.operate();

        System.out.println("\n=== Template Method ===");
        new StandardProcedure().operate();

        System.out.println("\n=== Sealed class switch ===");
        showState(new Idle());
        showState(new Moving());
        showState(new Emergency());
    }
}
