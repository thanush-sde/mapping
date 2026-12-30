package lambda;
interface apple{
    void display();
        }
public class noParameter {
    static void main() {

        apple a=()->{
            System.out.println("apple is a fruit");
        };
        a.display();
    }
}
