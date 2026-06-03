package QuePrctc;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;
  // Que link. ----->  https://www.geeksforgeeks.org/problems/java-arrays-set-11354/1?page=1&category=Java&sortBy=submissions
public class JavaArraysSet1GFG {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
/*   // this is for multidimensional array
        //Syntax
        ArrayList<ArrayList<Integer>> arr = new ArrayList<>();

        //initialization
        for (int i =0; i <1; i++){   // this loop is for list.
            arr.add(new ArrayList<>());
        }  */

/*
        // this for one dimensional 1D array
        ArrayList<Double> arr = new ArrayList<Double>(1000);
        double k = 0.00;
        double[] array = {k};
        //INPUT
        System.out.println("Enter elements to add in array list : ");

        for (double i =0; i<=k; i++){
            arr.add(sc.nextDouble());
        }
         for (double i =0; i<= k; i++){
            System.out.println(arr.get((int)i)); // pass index here, list[index] syntax will not work here.
        }
        System.out.println(Arrays.toString(array));
*/

      /*  int n = sc.nextInt(10);
        int[] arr = {n};

        System.out.println(average(arr)); */
        
    }
              static String average(int[] arr) {
              int sum = 0;
              int n = arr.length;

              if (n == 0) {
                  return "0.00";
              }

              for (int i = 0; i < n; i++) {
                  sum += arr[i];
              }

              double average = (double) sum / n;

              // Round to two decimal places and return as a string
              return String.format("%.2f", average);
    }
}
