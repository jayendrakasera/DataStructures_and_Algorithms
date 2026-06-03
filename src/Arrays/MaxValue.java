package Arrays;

import java.util.Arrays;

public class MaxValue {
    public static void main(String[] args) {

        int [] arr = {9, 18, 55, 21, 35, 28};
        System.out.println(Arrays.toString(arr));
        System.out.println("The maximum number in array is : " + max(arr));
    }
        //imagine that array is not empty.
        static int max(int[] arr){
        int maxVal = arr[0];

        for (int i=1; i< arr.length;i++){
            if (arr[i]>maxVal){
                maxVal=arr[i];
            }
        }
        return maxVal;
    }
}
