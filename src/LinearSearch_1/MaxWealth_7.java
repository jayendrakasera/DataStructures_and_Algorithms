package LinearSearch_1;
// Q. https://leetcode.com/problems/richest-customer-wealth/description/
public class MaxWealth_7 {
    public static void main(String[] args) {
    }

    public int maximumWealth(int[][] accounts) {
        //person = rows
        //accounts = cols
        int ans = Integer.MIN_VALUE;
        for (int person = 0; person < accounts.length; person++) {
            int sum =0;
            for (int account = 0; account < accounts[person].length; account++ ){
            sum += accounts[person][account];
            } // also observe both for loops by enhancing.
            // now we have sum of accounts of person
            // check with overall ans.
            if (sum>ans){
                ans = sum;
            }
        }
        return ans;
    }
}
