package Recursion_Vid23;

public class NumberExampleRecursion_1 {
    public static void main(String[] args) {
        print(1);
    }

    static void print ( int n){
        if ( n == 5){ // Base condition
            System.out.println(5);
            return;
        }
        System.out.println(n);

        // Recursive call
        print(n+1);
    }
}
