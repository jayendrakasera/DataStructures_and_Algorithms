package StacksAndQueues_Vid46;

public class DynamicStack_4 extends CustomStack_2 {

    public DynamicStack_4(){
        super(); // it will call CustomStack_1() , super keyword call this constructor from the parent class
    }

    public DynamicStack_4(int size){
        super(size);  // it will call CustomStack_1(int size) , super keyword call this constructor from the parent class
    }

    // here the pop(), isEmpty(). isFull(), peek() all methods are same from the CustomStack_1 , but we want to change something in push method so we override it.

    @Override
    public boolean push(int item){
        if (this.isFull()){
            // double the array size
            int[] temp = new int[data.length * 2];

            // copy all previous items in new data
            for (int i = 0; i < data.length; i++) {
                temp[i] = data[i]; // here it will copy the items of data[] into temp[]
            }
            data = temp; // now the items that will be inserted in data will now get inserted into temp as we did data = temp
        }
        // at this point we know that array is full
        // insert item
        return super.push(item);
    }
}
