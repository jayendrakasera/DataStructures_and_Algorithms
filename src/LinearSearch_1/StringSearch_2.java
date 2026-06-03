package LinearSearch_1;

public class StringSearch_2 {
    public static void main(String[] args) {

        String str = "jayendra";
        char target = 'k'; // change character here and check.
        System.out.println(search(str, target));
    }

    static boolean search(String str, char target){
        if (str.length() == 0){
            return false;
        }

        for (int i =0; i<str.length(); i++){
        if (target== str.charAt(i)){
            return true;
        }
        }
        return false;

    }
}
