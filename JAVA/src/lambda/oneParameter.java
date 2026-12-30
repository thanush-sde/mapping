package lambda;
interface welcome{
    void display(String name);
}
public class oneParameter {
    static void main() {
        welcome w=(name)->{
            System.out.println("welcome "+name);
        };
w.display("ram");
    }
}
