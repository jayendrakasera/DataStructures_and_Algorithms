package LinearSearch_1;
//search for minnimum number in the array.
public class MinimunNumber_4 {
    public static void main(String[] args) {
        int[] arr = {12, 19, 36, 25, 42, 4, 39, 57, 68, 71};
        System.out.println(min(arr));

    }

    // return the minimum value in the array.
    static int min(int[] arr){

        int ans = arr[0];
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] < ans) {
                ans = arr[i];
            }

            }
        return ans;
    }
}
