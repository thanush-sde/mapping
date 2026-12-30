package lambda;
interface Calculator{
    int add(int a,int b);
}
public class twoParameter {

    static void main() {
        Calculator c=(a,b)->a+b;
        System.out.println(c.add(10,20));
    }
}
