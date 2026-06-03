package StacksAndQueues_Vid46;

import com.sun.source.tree.BreakTree;

public class CustomQueue {
        protected int[] data;
        private static final int DEFAULT_SIZE = 10;

        int end = 0;

        public CustomQueue(){
            this(DEFAULT_SIZE);
        }

        public CustomQueue(int size){
            this.data = new int[size];
        }

        public boolean isFUll(){
            return end == data.length; //end is at last index
        }

        public int peek() throws StackException{
            if (isEmpty()){
                throw new StackException("Cannot peek from an empty stack!!");
            }
            return data[end];
        }

        public boolean isEmpty(){
            return end == 0;
    }

        public boolean insert (int item){
            if (isFUll()){
                return false;
            }
            data[end++] = item;
            return true;
        }

        public int remove() throws Exception {
            if (isEmpty()){
                throw new Exception ("Queue is empty");
            }

            int removed = data[0];

            // shift the element to the left
            for (int i = 1; i <end; i++) {
                data[i-1] = data[i];
            }
            end--;
            return removed;
        }

        public int front() throws Exception {
            if (isEmpty()) {
                throw new Exception("Queue is Empty");
            }
            return data[0];
        }

        public void display(){
            for (int i = 0; i < end; i++){
                System.out.print(data[i] + " <- ");
            }
            System.out.println("END");
        }
}
