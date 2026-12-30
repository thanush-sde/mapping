package lambda;
interface check{
    boolean result(int a);
}
public class evenOrOdd {
    static void main() {
        check c=(a)->{
            return a%2==0;
        };
        System.out.println(c.result(4));
    }
}
