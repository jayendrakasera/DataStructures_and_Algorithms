package Conditionals_and_Loops;
import java.util.Scanner;
public class CaseCheck {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("THIS WILL CHECK THE CASE OF FIRST CHARACTER OF WORD.");
        System.out.print("Enter a character or word : ");
        char ch = sc.next().trim().charAt(0);
        // .trim() will trim/delete/cut the unneeded spaces.
        // .chatAt(0) ----> represents character at index 0.

        if (ch >= 'a' && ch<= 'z'){
            System.out.println("Lowercase");
        }
        else{
            System.out.println("Uppercase");
        }
    }

}
