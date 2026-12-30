package lambda;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class arrayListLambda {
    static void main() {
        List<String> names= Arrays.asList("ram","jegan","sekar");
        names.forEach(name->System.out.println(name));
    }
}
