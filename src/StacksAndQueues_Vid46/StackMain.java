package StacksAndQueues_Vid46;

public class StackMain {
    public static void main(String[] args) throws StackException {

      //  CustomStack_1 stack = new CustomStack_1(5);

        DynamicStack stack = new DynamicStack(5);
     //   CustomStack_1 stack = new DynamicStack(5);  // also possible, can give reference of the parent class.

        stack.push(3);
        stack.push(6);
        stack.push(9);
        stack.push(12);
        stack.push(15);
        stack.push(18);

        System.out.println(stack.pop());
        System.out.println(stack.pop());
        System.out.println(stack.pop());
        System.out.println(stack.pop());
        System.out.println(stack.pop());
        System.out.println(stack.pop());


        // You will get error, it's an Exception.


    }
}
