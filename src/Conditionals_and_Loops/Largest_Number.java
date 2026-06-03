package Conditionals_and_Loops;

import java.util.Scanner;
public class Largest_Number {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter 3 numbers");
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();

        // Q. Find the largest number of 3.
        int max =a;

        if(b > max){
            max = b;
        }

        if(c > max){
            max = c;
        }
        System.out.print("The largest number out of 3 is : ");
        System.out.println(max);
    }
}
