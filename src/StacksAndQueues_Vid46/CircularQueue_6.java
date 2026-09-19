package StacksAndQueues_Vid46;

public class CircularQueue_6 {
     protected int[] data;
    private static final int DEFAULT_SIZE = 10;

    protected int end = 0;
    protected int front = 0;
    private int size = 0;

    public CircularQueue_6(){
        this(DEFAULT_SIZE);
    }

    public CircularQueue_6(int size){
        this.data = new int[size];
    }

    public boolean isFUll(){
        return size == data.length; //end is at last index
    }

    public boolean isEmpty(){
        return size == 0;
    }

    public boolean insert(int item){
        if (isFUll()){
            return false;
        }
        data[end++] = item;
        end = end % data.length;
        size++;
        return true;
    }

    public int remove() throws Exception {
        if (isEmpty()){
            throw new Exception ("Queue is empty");
        }

        int removed = data[front++];
         front = front % data.length;
         size--;
         return removed;
    }

    public int front() throws Exception {
        if (isEmpty()) {
            throw new Exception("Queue is Empty");
        }
        return data[front];
    }

    public void display(){
        if (isEmpty()){
            System.out.println("Empty");
            return;
        }
        int i = front;
        do {
            System.out.print(data[i] + " -> ");
            i++;
            i = i % data.length;
        } while (i != end);
            System.out.println("END");
    }
}
