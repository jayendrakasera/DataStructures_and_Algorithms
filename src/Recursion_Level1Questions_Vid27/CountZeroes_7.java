package Recursion_Level1Questions_Vid27;

public class CountZeroes_7 {
    public static void main(String[] args) {
        System.out.println( "No. of zeroes is : " + count(30102022));
    }

    static int count(int n){
        return helper (n ,0);
    }

    private static int helper(int n, int c){
        if (n == 0){
            return c;
        }
        int rem = n % 10;
        if (rem == 0){
            return helper(n/10 , c+1);
        }
            return helper(n/10, c);
    }
}
