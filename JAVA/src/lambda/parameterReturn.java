package lambda;
interface Cal{
    int add(int a,int b);
}
public class parameterReturn {
    static void main() {
        Cal c=(a,b)->{
            return a+b;
        };
        System.out.println(c.add(10,20));
    }

}
