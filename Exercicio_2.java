
class MinhaThread extends Thread {
    public void run() {
        for(int i = 0; i < 10; i++){
        System.out.println( getName() + " "  + i);
        }
    }
}

public class Exercicio_2 {
    public static void main(String[] args) {
        

        for (int i = 1; i <= 10; i++) {
            
            MinhaThread t = new MinhaThread();
            t.start();
        }

    }
}