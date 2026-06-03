package OOPM5_VID41.Abstract;

public abstract class Parent {

    int age;

    public Parent(int age){
        this.age = age;
    }

    // abstract static methods can not be overriden, you can just call them be method name
     static void hello(){
        System.out.println("hey");
    }

    // normal methods can be overrided
    void normal(){
        System.out.println("This is normal method");
    }

    abstract void career();
    abstract void partner();
}

