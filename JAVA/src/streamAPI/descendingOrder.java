package streamAPI;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class descendingOrder {
    static void main() {
        List<Integer> numbers= Arrays.asList(1,2,3,4,5,6);
        numbers.stream()
                .sorted(Comparator.reverseOrder())
                .forEach(System.out::println);
    }
}
