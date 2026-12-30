package streamAPI;

import java.util.Arrays;
import java.util.List;

public class first3 {
    static void main() {
        List<Integer> numbers= Arrays.asList(1,2,3,4,5);
        numbers.stream()
                .limit(3)
                .forEach(System.out::println);
    }
}
