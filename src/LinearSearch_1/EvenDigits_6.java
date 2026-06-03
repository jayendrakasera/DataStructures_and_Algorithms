package LinearSearch_1;

//Q. this is a leetcode question, question is to find numbers containing even digits.
public class EvenDigits_6 {
    public static void main(String[] args) {
       int[] arr = {12, 345, 2, 6, 7896};
        System.out.println(findNumbers(arr));
        System.out.println(digits(0));
    }

    static int findNumbers(int[] arr){
        int count = 0;
        for (int num: arr) {
            if (even(num)) {
                count++;
            }
        }
            return count;
    }

        //function to check the number either even or not.
    static boolean even(int num){
        int numberOfDigits = digits(num);
        return numberOfDigits % 2==0;
    }

    static int digits(int num){
         if (num <0){
            num = num * (-1);
        }

         if (num ==0){
             return 1;
         }
        int count =0;
        while (num>0){
            count++;
            num = num/10; // num /=10;
        }
        return count;
    }
}


