package Strings;

import java.util.Arrays;

public class String_1 {
    public static void main(String[] args) {
        float a = 254.1256f;
        //    System.out.printf("Formatted number is %.2f", a);

        //    System.out.println(Math.PI);
        //      System.out.printf("Pie: %.3f", Math.PI);

     //   System.out.printf("hello my name is %s and i am %s", "Jayendra", "Cool");
        // %s is a string placeholder in java
        // There are many placeholders in java, google placeholders to know about every placeholder.

        // ---> printing alphabets using String
        String series = "";
        for (int i = 0; i < 26; i++) {
            char ch = (char) ('a' + i);
            series = series + ch;
        }
        System.out.print("This is Performance : ");
        System.out.println(series);

        // ---> String Builder
        StringBuilder Alphabets = new StringBuilder();
        for (int i = 0; i < 26; i++) {
            char ch = (char) ('a' + i);
            Alphabets.append(ch);
        }
        System.out.print("This is String Builder : ");
        System.out.println(Alphabets);
        // or
       // System.out.println(Alphabets.toString());

        // There are many methods that are available to used with String Builder class
        Alphabets.deleteCharAt(0); // It deletes the character at index 0
        System.out.println(Alphabets);


        // Some other String methods
        String name = "Jayendra Kasera";
        System.out.println(Arrays.toString(name.toCharArray())); // it first converts string characters into array then add it to an Array.
        // There are many methods in Strings
        System.out.println(name.toLowerCase());
        System.out.println(name.indexOf('a'));
    }
}
