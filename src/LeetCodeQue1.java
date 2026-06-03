import java.util.Arrays;

public class LeetCodeQue1 {
    // https://leetcode.com/problems/two-sum/

    public static void main(String[] args) {
        int [] nums = {2,7,11,15};
        int target = 9;
        System.out.println(twoSum(nums, target));

    }
    public static int twoSum (int[] nums, int target){
        for (int i = 0; i <= nums.length-1; i++){
            for (int j = i+1; j <= nums.length -1; j++){
                if (nums[i] + nums[j] == target){
            //        return new int[]{i,j}; // showing error here but leet code accept this
                }
            }
        }
    //    return new int[]{-1, -1};   // showing error here but leet code accept this
        return 1; //COMMENT OUT THIS LINE IT IS NOT USABLE. uncomment the commented lines also
    }

}
