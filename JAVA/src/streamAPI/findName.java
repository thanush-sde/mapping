package streamAPI;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class findName {
    static void main() {
        List<String> names =
                Arrays.asList("Arun", "Bala", "Anand", "Ravi", "Ajay");
        List<String>result=names.stream()
                .filter(name->name.startsWith("A"))
                .collect(Collectors.toList());
        System.out.println(result);
    }
}
