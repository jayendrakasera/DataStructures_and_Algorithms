package Arrays;
import java.util.Scanner;
import java.util.ArrayList;

public class MultiArrayList {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        //Syntax
        ArrayList<ArrayList<Integer>> list = new ArrayList<>();

        //initialization
        for (int i =0; i <3; i++){   // this loop is for list.
            list.add(new ArrayList<>());
        }

        //add elements
        System.out.println("Enter elements to add in array : ");
        for (int i =0; i<3; i++){
            for (int j=0; j<3; j++){
                list.get(i).add(sc.nextInt());
            }
        }
        System.out.println(list);
    }
}
