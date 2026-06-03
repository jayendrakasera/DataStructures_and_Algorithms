package LinearSearch_1;

import java.util.Arrays;

public class SearchIn2DArray_5 {
    public static void main(String[] args) {
        int [][] arr = {
                {23, 4, 1},
                {18, 23, 3, 9},
                {78, 99, 34, 56},
                {18,22}
        };
        int target = 22;
        int[] ans = search(arr, target); // format of return value {row, column}
        System.out.println((Arrays.toString(ans)));
    }

    static int[] search(int[][] arr, int target){
        for (int r = 0; r <arr.length; r++) {
            for (int c =0; c< arr[r].length; c++){
                if (arr[r][c] == target){
                    return new int[]{r,c};

                }
            }
        }
        return new int[] {-1,-1};
    }
}
