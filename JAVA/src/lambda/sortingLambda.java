package lambda;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class sortingLambda {
    static void main() {
        List<Integer> numbers=new ArrayList<>(Arrays.asList(34,56,23,78,54));
        numbers.sort((a,b)->a-b);
        System.out.print(numbers);
    }
}
