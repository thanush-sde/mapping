package streamAPI;

import java.util.Arrays;
import java.util.List;

public class UpperCaseName {
    static void main() {
        List<String> names= Arrays.asList("ram","jegan","suresh");
        names.stream()
                .map(name->name.toUpperCase())
                .forEach(System.out::println);
    }
}
