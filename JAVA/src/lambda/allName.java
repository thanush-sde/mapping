package lambda;

import java.util.Arrays;
import java.util.List;

public class allName {
    static void main() {
        List<String> names= Arrays.asList("ram","sekar","jegan");
        names.forEach(name->System.out.println(name));
    }
}
