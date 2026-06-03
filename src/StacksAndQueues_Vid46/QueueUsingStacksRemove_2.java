package StacksAndQueues_Vid46;

import java.util.Stack;

public class QueueUsingStacksRemove_2 { // This is remove efficient solution of the previous que (QueueUsingStacks_1)

    private Stack<Integer> first;
    private Stack<Integer> second;

    public QueueUsingStacksRemove_2(){
        first = new Stack<>();
        second = new Stack<>();
    }

    public void add (int item) throws Exception{
        while (!first.isEmpty()){
            second.push(first.pop());
        }
        first.push(item);
        while (!second.isEmpty()){
            first.push(second.pop());
        }
    }

    public int remove() throws Exception{
        return first.pop();
    }

    public int peek() throws Exception{
       return first.peek();
    }

    public boolean isEmpty(){
        return first.isEmpty();
    }
}
