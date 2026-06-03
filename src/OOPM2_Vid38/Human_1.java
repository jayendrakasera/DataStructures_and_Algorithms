package OOPM2_Vid38;

public class Human_1 {

    // without creating main class i.e. public static void main , you cant run the code
        int age;
        int salary;
        String name;
        boolean married;

        static void message() {
            System.out.println("Hello World");
    }

        public Human_1(int age, String name, int salary, boolean married){
            this.age = age;
            this.name = name;
            this.salary = salary;
            this.married = married;

        //  this.message = message(); // it gives error
            Human_1.message(); // this is valid
        }
}
