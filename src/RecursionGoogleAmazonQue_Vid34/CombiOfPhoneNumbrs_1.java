package RecursionGoogleAmazonQue_Vid34;
// Quw 17 : https://leetcode.com/problems/letter-combinations-of-a-phone-number/
import java.util.ArrayList;

public class CombiOfPhoneNumbrs_1 {
    public static void main(String[] args) {
        System.out.println(letterCombinations("", "123"));
    }

    static ArrayList<String> letterCombinations (String p , String up){
        if (up.isEmpty()){
            ArrayList<String> list = new ArrayList<>();
            list.add(p);
            return list;
        }

        int digit = up.charAt(0) - '0'; // this will convert '2' to 2
        ArrayList<String> list = new ArrayList<>();
        for (int i =(digit - 1)*3; i<digit*3; i++){
            char ch = (char) ('a' +i);
            list.addAll(letterCombinations(p+ch, up.substring(1)));
            }
        return list;
    }


    //*** Leet code accepted this solution and this is edited by self without anyone's help not even AI.
    /*class Solution {
        public List<String> letterCombinations(String digits) {
            if(digits.isEmpty()) return new ArrayList<>();

            return helper ("", digits);
        }

        private List<String> helper (String p , String up){
            if (up.isEmpty()){
                ArrayList<String> list = new ArrayList<>();
                list.add(p);
                return list;
            }

            int digit = up.charAt(0) - '0'; // this will convert '2' to 2
            ArrayList<String> list = new ArrayList<>();
            for (int i =(digit - 2)*3; i<(digit -1)*3; i++){
                char ch = (char) ('a' +i);
                list.addAll(helper(p+ch, up.substring(1)));
            }
            return list;
        }

    }*/
}
