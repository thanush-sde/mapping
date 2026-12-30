package lambda;

public class threadLambda {
    static void main() {
        Runnable r=()->{
            for(int i=1;i<=5;i++){
                System.out.println("Thread "+i);
            }
        };
        Thread t=new Thread(r);
        t.start();
    }
}
