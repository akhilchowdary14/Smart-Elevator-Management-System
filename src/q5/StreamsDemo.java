package q5;

import java.util.List;
import java.util.stream.Stream;

/**
 * Q5: Sequential streams, laziness, single-use and parallel processing.
 */
public class StreamsDemo {
    public static void main(String[] args) {
        List<Integer> requests = List.of(2, 5, 12, 7, 15);

        System.out.println("=== Sequential stream: valid floors (1 to 10) ===");
        requests.stream()
                .filter(floor -> floor >= 1 && floor <= 10)
                .forEach(floor -> System.out.println("Valid floor: " + floor));

        System.out.println("\n=== Laziness demonstration ===");
        Stream<Integer> lazyStream = requests.stream()
                .filter(floor -> {
                    System.out.println("Checking floor " + floor);
                    return floor <= 10;
                });
        System.out.println("No filtering has happened before the terminal operation.");
        lazyStream.forEach(System.out::println);

        System.out.println("\n=== Single-use demonstration ===");
        Stream<Integer> oneUse = requests.stream();
        oneUse.forEach(floor -> System.out.print(floor + " "));
        System.out.println("\nA stream cannot be reused after a terminal operation.");

        System.out.println("\n=== Parallel stream: independent validation ===");
        requests.parallelStream()
                .filter(floor -> floor >= 1 && floor <= 10)
                .forEach(floor ->
                        System.out.println(Thread.currentThread().getName()
                                + " processed floor " + floor));

        System.out.println("\nUse forEachOrdered when encounter-order output is required:");
        requests.parallelStream()
                .filter(floor -> floor >= 1 && floor <= 10)
                .forEachOrdered(System.out::println);
    }
}
