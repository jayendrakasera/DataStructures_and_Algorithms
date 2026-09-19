package StacksAndQueues_Vid46;

public class DynamicQueue_7 extends CircularQueue_6 {

    public DynamicQueue_7(){
        super();
    }

    public DynamicQueue_7(int size){
        super(size);
    }

    @Override
    public boolean insert(int item) {
        if (this.isFUll()){
            // double the array size
            int[] temp = new int[data.length * 2];

            // copy all previous items in new data
            for (int i = 0; i < data.length; i++) {
                temp[i] = data[(front + i) % data.length]; // here it will copy the items of data[] into temp[]
            }
            front = 0;
            end = data.length;
            data = temp; // now the items that will be inserted in data will now get inserted into temp as we did data = temp
        }
        return super.insert(item);
    }
}
