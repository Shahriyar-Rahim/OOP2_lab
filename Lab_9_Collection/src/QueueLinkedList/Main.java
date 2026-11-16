package QueueLinkedList;

import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

public class Main {
    static void main(String[] args) {
        Queue<Integer> num = new LinkedList<>();
        Scanner sc = new Scanner(System.in);
        while (sc.hasNextInt()){
//            num.add(sc.nextInt());
            num.offer(sc.nextInt());
        }

        System.out.println(num);
//        System.out.println(num.peek());
//        System.out.println(num.poll());
        num.clear();
        System.out.println(num);
//        System.out.println(num.remove());
        System.out.println(num.poll());
    }
}
