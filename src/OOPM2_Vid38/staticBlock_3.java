package OOPM2_Vid38;
// this is a class to show initialization of static variables
public class staticBlock_3 {

    static int a = 4;
    static int b;

// will only run once, when the obj is created i.e. when the class is loaded for the first time
    static{
        System.out.println("I am in a static Block");
        b = a * 5;
    }

    public static void main(String[] args){
        staticBlock_3 obj = new staticBlock_3();
        System.out.println(staticBlock_3.a + " " + staticBlock_3.b);

        staticBlock_3.b += 3;
        System.out.println(staticBlock_3.a + " " + staticBlock_3.b);

        staticBlock_3 obj2 = new staticBlock_3();
        System.out.println(staticBlock_3.a + " " + staticBlock_3.b);

    }

}
