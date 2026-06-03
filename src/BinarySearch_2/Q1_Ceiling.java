package BinarySearch_2;

public class Q1_Ceiling {
    public static void main(String[] args) {

        int[] arr = {2, 3, 5, 9, 14, 16, 18}; // array must be sorted while using binary search.
        int target = 6;
        int ans = Ceiling(arr, target);
        System.out.println(ans);
    }
    //return the index of smallest no. > or = target.
    static int Ceiling (int[] arr, int target){

        // but what if the target number is greater than the greatest number in array
        if (target>arr[arr.length -1]){
            return -1;
        }
        int start =0;
        int end = arr.length-1;

        while (start <= end){
            //find the middle element
            //    int mid = (start + end)/2; // this may exceed the int range
            int mid = start + (end - start) / 2; // mid element found here

            if (target< arr[mid]){
                end = mid -1; // end is shifted here.
            }
            else if(target> arr[mid]){
                start = mid +1; // start is shifted here.
            }
            else {
                //ans found
                return mid;
            }
        }
        return start;
    }

}
