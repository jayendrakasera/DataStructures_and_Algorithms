package RecursionArrayQues_Vid28;

import java.util.ArrayList;
import java.util.Arrays;

public class ReturnArrayList_3 {
    public static void main(String[] args) {
        int [] arr = {1, 3, 5, 5, 6, 12, 23, 23, 54};
     //   System.out.println(list(arr, 5, 0, new ArrayList<>()));  // same output

        ArrayList<Integer> ans = list(arr, 5, 0 , new ArrayList<Integer>());
        System.out.println(ans);
    }

    static ArrayList<Integer> list (int[] arr, int target, int index, ArrayList<Integer> list){
     if (index == arr.length){
         return list;
     }
        if (arr[index] == target){
            list.add(index);
        }
        return list(arr, target, index +1, list);
    }
}
