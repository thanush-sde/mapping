package lambda;
import java.util.*;
public class nameSort {
    static void main() {
        List<String>names=Arrays.asList("ram","sekar","jegan");
        names.sort((a,b)->a.compareTo(b));
        System.out.println(names);
    }
}
