package BinarySearch_2;

public class OrderAgnosticBS_2 {
    public static void main(String[] args) {

    //    int[] arr = {-12, -8, -5, -1, 0, 15, 19, 22, 28, 54, 63, 75, 81, 86, 93, 101}; //sorted in ascending order.
        int[] arr = {99, 74, 56, 12, 8, 0, -1, -5, -12}; //sorted in descending order.
        int target = 74; // change target acc to array.
        int ans = orderAgnosticBS(arr, target);
        System.out.println(ans);
    }
    static int orderAgnosticBS (int[] arr, int target){
        int start =0;
        int end = arr.length-1;

        // find whether the array is sorted in ascending or descending.
        boolean isAscndng = arr[start] < arr[end];


        while (start <= end){
            //find the middle element
            //    int mid = (start + end)/2; // this may exceed the int range
            int mid = start + (end - start) / 2; // mid element found here

            if (arr[mid] == target){
                return mid;
            }
            if (isAscndng){
                // for ascending order array
                if (target< arr[mid]){
                    end = mid -1; // end is shifted here.
                } else if(target> arr[mid]){
                    start = mid +1; // start is shifted here.
                }
            }
            else{
                // for descending order array
                if (target> arr[mid]){
                    end = mid -1;
                } else if(target< arr[mid]){
                    start = mid +1;
                }
            }
        }
        return -1;
    }

}
