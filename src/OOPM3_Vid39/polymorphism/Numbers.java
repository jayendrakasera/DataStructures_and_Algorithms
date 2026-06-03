package OOPM3_Vid39.polymorphism;

public class Numbers {
    // Compile Time polymorphism or static polymorphism or Overloading

    int sum (int a, int b){
        return a + b;
    }

    int sum (int a, int b, int c){
        return a + b + c;
    }

    public static void main(String[] args) {
        Numbers obj = new Numbers();
        obj.sum(2,3);
        obj.sum(5,2,7);
    //    obj.sum(1,2, 3, 4);  // gives error because there is no functn sum in Numbers class that takes 4 argumnts
    }
}
