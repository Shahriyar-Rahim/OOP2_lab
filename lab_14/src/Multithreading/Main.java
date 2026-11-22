package Multithreading;

class Prothom extends Thread {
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

class Ditio extends Thread {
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
        Ditio d = new Ditio();
        p.start();
        d.start();
        System.out.println("Main ENds");
    }
}
