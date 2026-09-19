package StacksAndQueues_Vid46;

public class CustomStack_2 {
        protected int[] data;
        private static final int DEFAULT_SIZE = 10;

        int ptr = -1;

        public CustomStack_2(){
                this(DEFAULT_SIZE);

        }
        public CustomStack_2(int size){
                this.data = new int[size];
        }

        public boolean push(int item){
                if (isFull()){
                        System.out.println("Stack is full !!");
                        return false;
                }
                ptr++;
                data[ptr] = item;
                return true;
        }

        public int pop() throws StackException_3 {
                if (isEmpty()){
                        throw new StackException_3("Cannot pop from an empty stack!!");
                }
                /* int removed = data[ptr];
                ptr--;
                return removed; */

                return data[ptr--];
        }

        public int peek() throws StackException_3 {

                if (isEmpty()){
                        throw new StackException_3("Cannot peek from an empty stack!!");
                }
                return data[ptr];
        }

        public boolean isFull(){
                return ptr == data.length -1; // ptr is at last index
        }

        public boolean isEmpty(){
                return ptr == -1;
        }
}
