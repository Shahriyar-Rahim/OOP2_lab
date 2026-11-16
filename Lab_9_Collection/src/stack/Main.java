package stack;

import java.util.Stack;

public class Main {
    static void main(String[] args) {
        Stack<Integer> num = new Stack<>();
        num.push(1);
        num.push(2);
        System.out.println(num);
        System.out.println(num.peek());
        System.out.println(num.pop());
    }
}
