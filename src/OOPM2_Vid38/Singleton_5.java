package OOPM2_Vid38;

public class Singleton_5 {
  //  private int num = 0;
          Singleton_5(){
         }

         private static Singleton_5 instance;

         public static Singleton_5 getInstance(){
             // check whether 1 obj only is created or not
                if (instance == null){
                    instance = new Singleton_5();
                }
                return instance;
         }
}
