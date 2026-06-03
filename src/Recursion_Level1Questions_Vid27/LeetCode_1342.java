package Recursion_Level1Questions_Vid27;

// Question link
// https://leetcode.com/problems/number-of-steps-to-reduce-a-number-to-zero
public class LeetCode_1342 {
    public static void main(String[] args) {
       // Reduce(15);
        System.out.println(Reduce(15));
    }

    static int Reduce( int num){
        return helper(num, 0);
    }

    private static int helper ( int num, int steps){
        if (num == 0){
            return steps;
        }

        if (num % 2 == 0){
            return helper (num /2, steps+1);
        }
        return  helper ( num -1, steps +1);
    }
}

