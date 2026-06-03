package OOPM1_VID37;

public class ClassObjectsEtc_1 {
    public static void main(String[] args) {

       Student[] students = new Student[5];

        Student jayendra = new Student();

        jayendra.rollNo = 95;
        jayendra.name = "Jayendra Kasera";
        jayendra.marks = 7.44f;
        System.out.println(jayendra.rollNo);
        System.out.println(jayendra.name);
        System.out.println(jayendra.marks);

    } // REFER TO THE VIDEO EVERYTHING IS NOT MENTIONED HERE LIKE THE USE OF this KEYWORD,CONSTRUCTORS AND OTHER THINGS
}

// create a class
// for every single student
class Student {
    int rollNo;
    String name;
    float marks;
}
