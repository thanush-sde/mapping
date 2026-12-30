package lambda;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class printOnluEven {
    static void main() {
        List<Integer> numbers = Arrays.asList(1,2,3,4,5,6);
        numbers.forEach(num->{if(num%2==0){
            System.out.print(num+" ");}
        });
    }


}
