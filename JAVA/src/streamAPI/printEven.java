package streamAPI;

import java.util.Arrays;
import java.util.List;

public class printEven {
    static void main() {
        List<Integer>numbers= Arrays.asList(1,2,3,4,5,6);
        numbers.stream()
                .filter(n->n%2==0)
                .forEach(System.out::println);
    }
}
