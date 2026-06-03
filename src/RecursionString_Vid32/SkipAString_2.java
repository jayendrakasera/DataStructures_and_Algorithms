package RecursionString_Vid32;

public class SkipAString_2 {
    public static void main(String[] args) {
        System.out.println(skip("bacapplefh"));

        System.out.println(skip1("bacappfhle"));
    }

    static String skip ( String up){
        if (up.isEmpty()){
            return "";
        }

        if (up.startsWith("apple")){
            return skip(up.substring(5));
        }else{
            return up.charAt(0) + skip(up.substring(1));
        }
    }


    // skip the string app if it should not start apple
    static String skip1 ( String up){
        if (up.isEmpty()){
            return "";
        }
        if (up.startsWith("app") && !up.startsWith("apple")){
            return skip1(up.substring(3));
        }else{
            return up.charAt(0) + skip1(up.substring(1));
        }
    }
}
