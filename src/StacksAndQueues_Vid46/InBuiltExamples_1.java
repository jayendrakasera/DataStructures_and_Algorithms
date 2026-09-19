package StacksAndQueues_Vid46;

import java.util.*;

public class InBuiltExamples_1 {
    public static void main(String[] args) {
        // Stack
        System.out.println("This is Stack");
        Stack<Integer> stack = new Stack<>();

        stack.push(34);
        stack.push(18);
        stack.push(43);
        stack.push(25);
        stack.push(92);

        System.out.println(stack.pop());
        System.out.println(stack.pop());
        System.out.println(stack.pop());
        System.out.println(stack.pop());
        System.out.println(stack.pop());

        //Queue
        System.out.println("This is Queue");
        Queue<Integer> queue = new LinkedList<>();

        queue.add(3);
        queue.add(6);
        queue.add(9);
        queue.add(12);
        queue.add(15);

        System.out.println(queue.remove());
        System.out.println(queue.remove());
        System.out.println(queue.remove());
        System.out.println(queue.remove());
        System.out.println(queue.remove());

        // Java Deque
        Deque<Integer> deque = new ArrayDeque<>();


    }
}
