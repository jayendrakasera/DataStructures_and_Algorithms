import java.util.Arrays;

public class BubbleSort {
    public static void main(String[] args) {
        int[] arr = {1, -55, -10, 0, 55, 35};
       // int[] arr = {1, 2, 3, 4, 5};
        bubble(arr);
        System.out.println(Arrays.toString(arr));
    }

    static void bubble(int[] arr){
        boolean swappped;
        // run the steps n-1 times
        for (int i = 0; i < arr.length; i++) {
            swappped = false;
            // for each step(pass), max item will come at the last respective index
            for (int j = 1; j < arr.length - i; j++) {
                // swap if the item is smaller than the previous item.
                if (arr[j] < arr[j-1]){
                    // swap
                    int temp = arr[j];
                    arr[j] = arr[j-1];
                    arr[j-1] = temp;
                    swappped = true;
                }
            }
    // if you did not swap for the particular value of i, it means that the array is sorted hence stop the program
            if (!swappped){ // !false = true
                break;
            }

        }
    }
}
