import java.util.Date;

class MinhaThread extends Thread {

    public void run() {
        System.out.println( getName() + " " + new Date());
    }
}

public class Exercicio_1 {
    public static void main(String[] args) {

        for (int i = 1; i <= 10; i++) {
            MinhaThread t = new MinhaThread();
            t.start();
        }

    }
}