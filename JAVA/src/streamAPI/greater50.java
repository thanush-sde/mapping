package streamAPI;

import javax.rmi.ssl.SslRMIClientSocketFactory;
import java.util.Arrays;
import java.util.List;

public class greater50 {
    static void main() {
        List<Integer> numbers= Arrays.asList(45,32,67,89,23,45);
        numbers.stream()
                .filter(n->n>50)
                .forEach(System.out::println);
    }
}
