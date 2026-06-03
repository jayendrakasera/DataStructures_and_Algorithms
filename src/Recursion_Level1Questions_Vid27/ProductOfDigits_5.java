package Recursion_Level1Questions_Vid27;

public class ProductOfDigits_5 {
    public static void main(String[] args) {
        int ans = DgtPdt(1342); // 1 * 3 * 4 * 2
        System.out.println(ans);
    }

    static int DgtPdt(int n){
        if(n%10==n){
            return n;
        }
        return (n%10) * DgtPdt(n/10);
    }
}
