package streamAPI;

import java.util.Arrays;
import java.util.List;

public class nameLength {
    static void main() {
        List<String> names= Arrays.asList("ram","rajesh","jegan");
        names.stream()
                .forEach(name->System.out.println(name.length()));
    }
}
