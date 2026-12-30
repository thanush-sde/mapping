package streamAPI;

import java.util.Arrays;
import java.util.List;

public class printAllNumber {
    static void main() {
        List<Integer> number= Arrays.asList(1,2,3,4,5,6);
        number.stream()
                .forEach(n->System.out.println(n));
    }
}
