package lambda;
interface mul{
    int result(int a);
}
public class square {
    static void main() {
        mul m=(num)->{
            return num*num;
        };
        System.out.println(m.result(5));
    }
}
