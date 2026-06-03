package OOPM5_VID41.Abstract;

public class Main {
    public static void main(String[] args) {
        Son son = new Son(30);
        son.career();
        son.partner();
        son.normal();

        Daughter daughter = new Daughter(28);
        daughter.career();
        daughter.partner();

        Parent.hello();
    }
}
