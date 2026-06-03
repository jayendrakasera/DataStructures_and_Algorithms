package LinearSearch_1;

public class SearchInRange_3 {
    public static void main(String[] args) {
        int[] arr = {9, 12, 19, 36, 25, 42, 39, 57, 68, 71};
        int target = 36; // change element here and check.
        int ans = linearSearch(arr, target, 2, 7);
        System.out.println(ans);
    }
// same as liner search just here we have to declare start and end as Range.
    static int linearSearch(int[] arr, int target, int start, int end) {
        if (arr.length == 0) {
            return -1;
        }

        //run for a loop
        for (int index = start; index <= end; index++) {
            //check for element at every index if it is = target.
            int element = arr[index];
            if (element == target) {
                return index;
            }
        }
        // this line will execute if none of the return statements above have executed.
        // hence element not found.
        return -1;
    }
}
