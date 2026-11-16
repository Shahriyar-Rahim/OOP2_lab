package Deque;

import java.util.ArrayDeque;

public class Main {
    static void main(String[] args) {
        ArrayDeque<Integer> num = new ArrayDeque<>();
        num.offer(5);
        num.offerFirst(84);
        num.offerFirst(654);
        num.offer(85);
        num.offerLast(651);

        System.out.println(num);

        System.out.println(num.peekFirst());
        System.out.println(num.peekLast());
        System.out.println(num.pollFirst());
        System.out.println(num);
        System.out.println(num.pollLast());
        System.out.println(num);

        //characteristics of queue is insert from back, delete from front
    }
}
