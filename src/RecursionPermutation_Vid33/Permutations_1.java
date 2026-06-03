package RecursionPermutation_Vid33;

import java.util.ArrayList;

public class Permutations_1 {
    public static void main(String[] args) {
        permutations("", "abc");

        System.out.println(permutationsList("", "abc"));

        int ans = permutationsCount("", "abc");
        System.out.println(ans);
    }

    static void permutations ( String p , String up){
        if (up.isEmpty()){
            System.out.println(p);
            return;
        }

        char ch = up.charAt(0);
        for (int i = 0; i <= p.length(); i++){
            String f = p.substring(0, i); // first
            String s = p.substring(i, p.length()); // second
            permutations(f + ch + s , up.substring(1));
        }
    }

    // return as array list

    static ArrayList<String> permutationsList(String p, String up){
        if (up.isEmpty()){
            ArrayList<String> list = new ArrayList<>();
            list.add(p);
            return list;
        }
        char ch = up.charAt(0);

        ArrayList<String> ans = new ArrayList<>();
        for (int i = 0; i <= p.length(); i++){
            String f = p.substring(0, i); // first
            String s = p.substring(i, p.length()); // second
            ans.addAll(permutationsList(f + ch + s , up.substring(1)));
        }
        return ans;
    }

    static int permutationsCount ( String p , String up){
        if (up.isEmpty()){
            return 1;
        }
        int count = 0;
        char ch = up.charAt(0);
        for (int i = 0; i <= p.length(); i++){
            String f = p.substring(0, i); // first
            String s = p.substring(i, p.length()); // second
            count = count + permutationsCount(f + ch + s , up.substring(1));
        }
        return count;
    }
}
