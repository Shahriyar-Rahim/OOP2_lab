package PriorityQueue;

import java.util.PriorityQueue;
import java.util.Queue;

public class Main {
    static void main(String[] args) {
        PriorityQueue<Integer> num = new PriorityQueue<>();  //in backend it uses minHeap (heapify)
        num.add(30);
        num.add(10);
        num.add(20);
        num.add(40);

        System.out.println(num);
    }
}
