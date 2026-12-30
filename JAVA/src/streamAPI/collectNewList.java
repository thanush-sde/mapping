package streamAPI;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class collectNewList {
    static void main() {
        List<Integer> numbers= Arrays.asList(1,2,3,4,5);
        List<Integer>result=numbers.stream()
                .filter(n->n%2==0)
                .collect(Collectors.toList());
        System.out.println(result);
    }
}
