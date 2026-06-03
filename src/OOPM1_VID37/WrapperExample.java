package OOPM1_VID37;

public class WrapperExample {
    public static void main(String[] args) {
        int a = 10;
        int b = 20;

        Integer num = 45;

        swap(a , b);

        System.out.println(a + " "+b); // It will not swap

        final int bomus = 3;
        // bonus = 5; // Cant do this
        // this is only for primitive data Types like int, float, String, boolean, double which is defined in java lang


        final A kunal = new A("Kunal Kushwaha");
        kunal.name = "other name";

        // when a non-primitive dataType is final you can not reassign it
        // kunal = new A ("other name");

        A obj;
        for (int i = 0; i < 10000; i++) { // increase loop run till value of i which is 10000 now then run and check differences. this is called garbage collection in java
            obj = new A("random name");
        }
    }
    static void swap (int a, int b){
            int temp = a;
            a = b;
            b = temp;
    }
}

class A {
    final int num = 10;
    String name;

    // this is called Constructor
    public A(String name){
    //    System.out.println("object created");
        this.name = name;
    }

    @Override
    protected void finalize() throws Throwable {
        System.out.println("object is destroyed");
    }
}
