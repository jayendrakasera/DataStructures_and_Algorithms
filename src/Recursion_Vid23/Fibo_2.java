package Recursion_Vid23;

public class Fibo_2 {
    public static void main (String[] args){
        System.out.println(Fibo(3));
    }
    
    static int Fibo (int n){
        // base condition
        if (n < 2){
            return n;
        }
        return Fibo(n - 1) + Fibo(n - 2);
    }
}

