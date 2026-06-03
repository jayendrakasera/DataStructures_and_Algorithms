package OOPM4_Vid40.accessModifier;

public class SubClass extends A {
    public SubClass(int num, String name) {
        super(num, name);
    }

    public static void main(String[] args) {
        SubClass obj = new SubClass(45, "Jayendra");
        int n = obj.num;
    }
}

class subSubClass extends SubClass{
    public subSubClass(int num,String name){
        super(num,name);
    }
    public static void main(String[] args) {
        subSubClass obj = new subSubClass(45, "Jayendra");
        int n = obj.num;
    }
}
class SubClass2 extends A{
        public SubClass2(int num, String name){
            super(num, name);
        }
        public static void main(String[] args) {
            SubClass2 obj = new SubClass2(45 , "Jayendra");
                int n = obj.num;
        }

    }

