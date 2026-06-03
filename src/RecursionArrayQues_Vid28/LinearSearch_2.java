package RecursionArrayQues_Vid28;

public class LinearSearch_2 {
    public static void main(String[] args) {
        int [] arr = {1, 3, 5, 12, 22, 36};
        System.out.println(linearS(arr, 12, 0));
        System.out.println("Index no. target is :  " + findIndex(arr, 12, 0));
    }

    static boolean linearS( int [] arr, int target , int index){
        if (index == arr.length){
            return false;
        }
        return arr[index] == target || linearS(arr, target, index+1);
    }

    static int findIndex( int [] arr, int target , int index){
        if (index == arr.length){
            return -1;
        }
        if (arr[index] == target){
            return index;
        } else {
            return findIndex(arr, target, index+1);
        }
    }
}
