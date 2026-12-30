package streamAPI;

import java.util.Arrays;
import java.util.List;

public class ascendingOrder {
    static void main() {
        List<Integer> numbers= Arrays.asList(45,76,34,89,44);
        numbers.stream()
                .sorted()
                .forEach(System.out::println);
    }
}
