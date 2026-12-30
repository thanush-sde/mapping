package streamAPI;

import java.util.Arrays;
import java.util.List;

public class sum {
    static void main() {
        List<Integer> numbers= Arrays.asList(1,2,3,4,5);
        int sum=numbers.stream()
                .mapToInt(Integer::intValue)
                .sum();
        System.out.println(sum);
    }
}
