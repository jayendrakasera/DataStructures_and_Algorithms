package Conditionals_and_Loops;
import java.util.Scanner;

public class Fibonnacci {

    // Q. guessing the fibonnacci number at the n th position. <--------------
    // Fibonnacci series : 0,1,2,3,5,8,13.......
    /* in Fibonnacci series 0 and 1 is already there in series as first two nos. of series and the
    next no. will be sum of previous two numbers. */

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the position to get no. at that postn in fibo series : ");
        int n = sc.nextInt();
        int a  = 0;
        int b = 1;
        int Count = 2;

        while (Count <=n){
            int temp = b;
            b = a + b;
            a = temp;
            Count ++;
        }
        System.out.println(b);
    }

}
