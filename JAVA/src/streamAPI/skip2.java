package streamAPI;

import java.util.Arrays;
import java.util.List;

public class skip2 {
    static void main() {
        List<Integer> numbers= Arrays.asList(1,2,3,4,5);
        numbers.stream()
                .skip(2)
                .forEach(System.out::println);
    }
}
