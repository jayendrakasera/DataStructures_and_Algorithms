package QuePrctc;

import java.util.Scanner;

public class ReverseString {
    static String revStr(String s) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a string: ");
         s = sc.nextLine();

        // Method 1: Using StringBuilder
        String reversed1 = new StringBuilder(s).reverse().toString();
        System.out.println("Reversed using StringBuilder: " + reversed1);

        // Method 2: Using a loop
        String reversed2 = reverseUsingLoop(s);
        System.out.println("Reversed using loop: " + reversed2);

        sc.close();
        return reversed1;
    }

    public static String reverseUsingLoop(String str) {
        StringBuilder reversed = new StringBuilder();
        for (int i = str.length() - 1; i >= 0; i--) {
            reversed.append(str.charAt(i));
        }
        return reversed.toString();
    }
}
