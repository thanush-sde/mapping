package streamAPI;

import java.util.Arrays;
import java.util.List;

public class removeDuplicates {
    static void main() {
        List<Integer> numbers= Arrays.asList(1,2,3,4,5,5,6,7,8,8);
        numbers.stream()
                .distinct()
                .forEach(System.out::println);
    }
}
