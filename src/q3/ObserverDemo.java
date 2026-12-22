package q3;

import java.util.ArrayList;
import java.util.List;

/**
 * Q3: Observer-based notifications for floor requests and emergencies.
 */
public class ObserverDemo {
    interface ElevatorObserver {
        void onElevatorEvent(String event);
    }

    static class PassengerDisplay implements ElevatorObserver {
        @Override
        public void onElevatorEvent(String event) {
            System.out.println("Passenger display: " + event);
        }
    }

    static class MaintenanceTeam implements ElevatorObserver {
        @Override
        public void onElevatorEvent(String event) {
            System.out.println("Maintenance team: " + event);
        }
    }

    static class ElevatorEventSource {
        private final List<ElevatorObserver> observers = new ArrayList<>();

        public void subscribe(ElevatorObserver observer) {
            if (observer != null && !observers.contains(observer)) {
                observers.add(observer);
            }
        }

        public void unsubscribe(ElevatorObserver observer) {
            observers.remove(observer);
        }

        private void publish(String event) {
            // Copy avoids iteration errors if a subscriber changes subscriptions in a callback.
            for (ElevatorObserver observer : List.copyOf(observers)) {
                observer.onElevatorEvent(event);
            }
        }

        public void requestFloor(int floor) {
            publish("Floor " + floor + " requested");
        }

        public void emergencyStop() {
            publish("EMERGENCY STOP activated");
        }
    }

    public static void main(String[] args) {
        ElevatorEventSource elevator = new ElevatorEventSource();
        PassengerDisplay passenger = new PassengerDisplay();
        MaintenanceTeam maintenance = new MaintenanceTeam();

        elevator.subscribe(passenger);
        elevator.subscribe(maintenance);

        elevator.requestFloor(5);
        elevator.emergencyStop();

        elevator.unsubscribe(passenger);
        elevator.requestFloor(2);
    }
}
