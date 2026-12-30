package streamAPI;

import java.util.Arrays;
import java.util.List;

public class average {
    static void main() {
        List<Integer> numbers= Arrays.asList(1,2,3,4,5);
        double average=numbers.stream()
                .mapToInt(Integer::intValue)
                .average()
                .orElse(0.0);
        System.out.println(average);
    }
}
