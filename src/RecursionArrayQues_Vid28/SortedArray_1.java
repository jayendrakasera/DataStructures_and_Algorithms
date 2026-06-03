package RecursionArrayQues_Vid28;

public class SortedArray_1 {
    public static void main(String[] args) {
        int[] arr = {1, 3, 5, 12, 18, 22, 36};
        System.out.println(sorted(arr , 0));
    }

    static boolean sorted ( int[] arr, int index){
        if ( index == arr.length -1){
            return true;
        }

        return arr[index] < arr[index + 1] && sorted(arr, index + 1);
    }
}
