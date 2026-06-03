package Arrays;

import java.util.Arrays;

public class MaxValueInRange {
    public static void main(String[] args) {

        int[] arr = {9, 18, 10, 85, 35, 28};
        System.out.println(Arrays.toString(arr));
        System.out.println(max(arr, 1, 4));
    }

    static int max(int[] arr, int FrmIndx, int ToIndx) {
            int maxVal = arr[0];
            for (int i = FrmIndx; i<ToIndx; i++){
                if (arr[i]>maxVal){
                    maxVal= arr[i];
                }
            }
            return maxVal;

    }
}