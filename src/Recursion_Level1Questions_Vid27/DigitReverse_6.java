package Recursion_Level1Questions_Vid27;

public class DigitReverse_6 {

    static int sum = 0;
    static void Rev1 (int n){
        if (n==0){
            return;
        }
        int Remainder = n%10;
        sum = sum *10 + Remainder;
        Rev1(n/10);
    }

    public static void main(String[] args) {
        Rev1(1234);
        System.out.println(sum);

    }
}
