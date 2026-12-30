package lambda;

import java.util.Arrays;
import java.util.List;

public class greater50 {
    static void main() {
        List<Integer> numbers= Arrays.asList(1,56,34,78,90,23,45,12);
        numbers.forEach(num->{
            if(num>50){
                System.out.println(num);
            }
        });
    }
}
