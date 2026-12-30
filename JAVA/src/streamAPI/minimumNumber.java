package streamAPI;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class minimumNumber {
    static void main() {
        List<Integer> numbers= Arrays.asList(1,2,3,4,5);
        Optional<Integer>min=numbers.stream().
                min(Integer::compareTo);
        System.out.println(min.orElse(0));
    }
}
