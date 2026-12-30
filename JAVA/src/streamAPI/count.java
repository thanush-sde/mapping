package streamAPI;

import java.util.Arrays;
import java.util.List;

public class count {
    static void main() {
        List<Integer> numbers= Arrays.asList(1,2,3,4,5);
        Long n=numbers.stream()
                .count();
        System.out.println(n);
    }
}
