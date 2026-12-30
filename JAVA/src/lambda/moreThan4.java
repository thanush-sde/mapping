package lambda;

import java.util.Arrays;
import java.util.List;

public class moreThan4 {
    static void main() {
        List<String> names= Arrays.asList("ram","sekar","jegan");
        names.forEach(name->{
            if(name.length()>4){
                System.out.println(name);
            }
        });
    }
}
