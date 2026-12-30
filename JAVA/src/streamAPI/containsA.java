package streamAPI;

import java.util.Arrays;
import java.util.List;

public class containsA {
    static void main() {
        List<String> names =
                Arrays.asList("Arun", "Bala", "Anand", "R-i", "Ajay");
        names.stream()
                .filter(name->name.toLowerCase().contains("a"))
                .forEach(System.out::println);
    }
}
