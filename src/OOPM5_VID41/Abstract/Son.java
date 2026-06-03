package OOPM5_VID41.Abstract;

public class Son extends Parent {

    public Son(int age){
        super(age);
    }
    @Override
    void career() {
        System.out.println("I am going to be a doctor");
    }

    @Override
    void partner() {
        System.out.println("I love paper potts");
    }

    @Override
    void normal() {
        super.normal();
    }
}
