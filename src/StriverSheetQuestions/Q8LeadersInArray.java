package StriverSheetQuestions;

import java.util.*;
import java.util.ArrayList;

// https://takeuforward.org/data-structure/leaders-in-an-array
public class Q8LeadersInArray {

        //Function to find leaders in an array.
        public ArrayList<Integer> leaders(int[] nums) {
            ArrayList<Integer> ans = new ArrayList<>();

            // Iterate through each element in nums
            for (int i = 0; i < nums.length; i++) {
                boolean leader = true;

            /* Check whether nums[i] is greater
            than all elements to its right */
                for (int j = i + 1; j < nums.length; j++) {
                    if (nums[j] >= nums[i]) {
                    /* If any element to the right is greater
                    or equal, nums[i] is not a leader */
                        leader = false;
                        break;
                    }
                }

                // If nums[i] is a leader, add it to the ans list
                if (leader) {
                    ans.add(nums[i]);
                }
            }

            // Return the leaders
            return ans;
        }

        public static void main(String[] args) {
            int[] nums = {1, 2, 5, 3, 1, 2};

            // Create an instance of the Solution class
            Q8LeadersInArray finder = new Q8LeadersInArray();

            // Get leaders using class method
            ArrayList<Integer> ans = finder.leaders(nums);

            System.out.print("Leaders in the array are: ");
            for (int leader : ans) {
                System.out.print(leader + " ");
            }
            System.out.println();
        }
}
