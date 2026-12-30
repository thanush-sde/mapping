package lambda;
interface cal{
    int result(int a,int b);
}
public class calculator {
    static void main() {
        cal add=(a,b)-> a+b;
        cal sub=(a,b)-> a-b;
        cal mul=(a,b)-> a*b;
        cal div=(a,b)-> a/b;
        System.out.println(add.result(10,5));
        System.out.println(sub.result(10,5));
        System.out.println(mul.result(10,5));
        System.out.println(div.result(10,5));
    }
}
