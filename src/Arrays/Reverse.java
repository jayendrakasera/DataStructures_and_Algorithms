package Arrays;

import java.util.Arrays;
//Q. reverse the given array?
public class Reverse {
    public static void main(String[] args) {
        int [] arr = {9, 18, 85, 35, 28};
        reverse(arr);
        System.out.println(Arrays.toString(arr));
    }

    static void  reverse(int[] arr){

       int start =0;
       int end= arr.length-1;

        while (start<end){
            //swap
            swap(arr, start, end);
            start++;
            end--;
        }
    }
    static void swap(int[] arr, int FrmIndx, int ToIndx){
                int temp = arr [FrmIndx];
                arr[FrmIndx] = arr[ToIndx];
                arr[ToIndx] = temp;

    }
}
