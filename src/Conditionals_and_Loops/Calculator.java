package Conditionals_and_Loops;
import java.util.Scanner;
public class Calculator {
    // This is last Que of this package.

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // Take input from the user untill user press 'x' or 'X'.

        int ans = 0;
        while (true) {
            System.out.println("Enter the operator : ");
            char op = sc.next().trim().charAt(0);
            if (op == '+' || op == '-' || op == '*' || op == '/' || op == '%') {
                //input two numbers
                System.out.println("Enter two numbers");
                System.out.println("Enter number 1 : ");
                int num1 = sc.nextInt();
                System.out.println("Enter number 2 : ");
                int num2 = sc.nextInt();

                if (op == '+') {
                    ans = num1 + num2;
                }
                if (op == '-') {
                    ans = num1 - num2;
                }
                if (op == '*') {
                    ans = num1 * num2;
                }
                if (op == '/') {
                    if (num2 != 0)
                        ans = num1 / num2;
                }
                if (op == '%') {
                    ans = num1 % num2;
                }
            }
            else if (op == 'x' || op == 'X') {
                System.out.println("thank you for using!");
                    break;
                } else {
                    System.out.println("invalid operation!!");
                }
                System.out.println(ans);
            }
        }
    }