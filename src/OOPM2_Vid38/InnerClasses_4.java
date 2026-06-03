package OOPM2_Vid38;

public class InnerClasses_4 {

    static class Test {
        String name;
        public Test (String name){
            this.name = name;
        }
    }

    public static void main(String[] args) {
        Test a = new Test("Jayendra");
        Test b = new Test("Kunal");

        System.out.println(a.name);
        System.out.println(b.name);
    }
}
