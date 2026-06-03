package Recursion_Level1Questions_Vid27;

public class DigitSum_4 {
    public static void main(String[] args) {
        int ans = DigitSum(1342); // 1 + 3 + 4 + 2
        System.out.println(ans);
    }

    static int DigitSum(int n){
        if (n == 0){
            return 0;
        }
        return (n%10) + DigitSum(n/10);
    }
}
