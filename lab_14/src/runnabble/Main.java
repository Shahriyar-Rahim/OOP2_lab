package runnabble;

class Prothom implements Runnable {
    public void run() {
        for(int i = 0; i<=50; i++){
            System.out.println("From thread-1 " + i + " " + Thread.currentThread().getName());
            try {
                Thread.sleep(2000);
            } catch (InterruptedException e) {
                System.out.println(e.getMessage());
            }
        }
        System.out.println("\n");
    }
}

class Ditio implements Runnable {
    public void run() {
        for(int i = 51; i<=100; i++){
            System.out.println("From thread-2 " + i + " ");
            try {
                Thread.sleep(2000);
            } catch (InterruptedException e) {
                System.out.println(e.getMessage());
            }
        }
        System.out.println("\n");
    }
}

public class Main {
    static void main() {
        System.out.println("Main start " +Thread.currentThread().getName());
        Prothom p = new Prothom();
        Thread t1 = new Thread(p);
        Thread t2 = new Thread(new Ditio());
        t1.start();
        t2.start();
        System.out.println("Main ENds");
    }
}
