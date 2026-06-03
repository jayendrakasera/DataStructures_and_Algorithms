package OOPM4_Vid40.accessModifier;

public class objectDemo {

    int num;
    float gpa;

    public objectDemo(int num,float gpa){
        this.num = num;
        this.gpa = gpa;
    }

    // it gives the random unique number
    // we will go in details of how to create it in hashmap lecture
    @Override
    public int hashCode() {
        return super.hashCode();
    }

    @Override
    public boolean equals(Object obj) {
        return this.num == ((objectDemo)obj).num; // this will compare only num in objects
    }

    @Override
    protected Object clone() throws CloneNotSupportedException {
        return super.clone();
    }

    @Override
    public String toString() {
        return super.toString();
    }

    public static void main(String[] args) {
        objectDemo obj1 = new objectDemo(12, 8.9f);
        objectDemo obj2 = new objectDemo(12, 7.8f);

//        System.out.println(obj1.hashCode());
//        System.out.println(obj2.hashCode());

        if (obj1 == obj2){
            System.out.println("obj1 is equal to obj2");
        }
        if (obj1.equals(obj2)){
            System.out.println("obj1 is equal to obj2");
        } // both are same but .equals is more efficient

        System.out.println(obj1.getClass().getName());
    }
}
