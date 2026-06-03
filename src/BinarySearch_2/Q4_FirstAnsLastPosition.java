package BinarySearch_2;

import java.util.Arrays;

public class Q4_FirstAnsLastPosition {
    public static void main(String[] args) {

        int[] nums = {5,7,7,7,8,8,10};
        int target = 7;
        System.out.println(Arrays.toString(searchRange(nums, target)));

    }
    public static int[] searchRange(int[] nums, int target) {
        int [] ans = {-1, -1};
        //check for the first occurrence of target first.
        int start = search(nums, target, true);
        int end = search(nums, target, false);

        ans[0]= start;
        ans[1]= end;

    return ans;
    }
    //this function just return the index value of target.
   static int search(int[] nums, int target, boolean findStartIndex ) {

        int ans = -1;
        int start = 0;
        int end = nums.length - 1;
        // find the middle element.
        while (start <= end) {
            //find the middle element
            //    int mid = (start + end)/2; // this may exceed the int range
            int mid = start + (end - start) / 2; // mid element found here

            if (target < nums[mid]) {
                end = mid - 1; // end is shifted here.
            } else if (target > nums[mid]) {
                start = mid + 1; // start is shifted here.
            } else {
                //potential ans found.
                ans = mid;
                if (findStartIndex){
                    end = mid -1;
                }else{
                    start = mid+1;
                }
            }
        }
        return ans;
    }
}
