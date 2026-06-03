package RecursionString_Vid32;

public class SkipACharacter_1 {
    public static void main(String[] args) {
        skip("" , "baccad" );

        System.out.println(skip1("baccdah"));
    }

    static void skip (String p, String up){
        // Here p = processed (new string with changes) and up = unprocessed (existing or given string)
        // To understand clearly consider p= a & up= b
        if (up.isEmpty()){
            System.out.println(p);
            return;
        }

        char ch = up.charAt(0);

        if (ch == 'a'){
            skip(p, up.substring(1));
        }else{
            skip(p + ch, up.substring(1));
        }
    }

    static String skip1 (String up){
        if (up.isEmpty()) {
            return "";
        }
            char ch = up.charAt(0);

            if (ch == 'a'){
               return skip1(up.substring(1));
            }else{
               return ch + skip1(up.substring(1));
            }
        }
    }
