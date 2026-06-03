package Arrays;
import java.util.Scanner;
import java.util.ArrayList;

public class ArrayListJava {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        //Syntax
        ArrayList<Integer> list = new ArrayList<>(5);
/*
        listArr.add(55);
        listArr.add(65);
        listArr.add(75);
        listArr.add(85);
        listArr.add(95);
        listArr.add(655);
        listArr.add(65);
        listArr.add(125);
        listArr.add(57221);
        listArr.add(442);

        System.out.println(listArr);

    //    System.out.println(listArr.contains(5));

        listArr.set(0,99); // element at 0th index (55) is changed to 99.
        System.out.println(listArr);

        listArr.remove(2); // element at index 2 is deleted/removed.
        System.out.println(listArr);
*/
        //INPUT
        System.out.println("Enter elements to add in array list : ");
        for (int i =0; i<5; i++){
            list.add(sc.nextInt());
        }
        for (int i =0; i<5; i++){
            System.out.println(list.get(i)); // pass index here, list[index] syntax will not work here.
        }
        System.out.println(list);
    }
}
