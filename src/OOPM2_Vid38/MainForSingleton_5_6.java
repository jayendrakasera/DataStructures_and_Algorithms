package OOPM2_Vid38;

public class MainForSingleton_5_6 {
    public static void main(String[] args) {

        Singleton_5  obj = Singleton_5.getInstance();

        Singleton_5  obj1 = Singleton_5.getInstance();

        Singleton_5  obj3 = Singleton_5.getInstance();

        // all 3 reference variables are pointing to just one variable
    }
}
