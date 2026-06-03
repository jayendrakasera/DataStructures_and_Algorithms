package BinarySearch_2;
// Binary search code
public class BS_Code_1 {
    public static void main(String[] args) {

        int[] arr = {-12, -8, -5, -1, 0, 15, 19, 22, 28, 54, 63, 75, 81, 86, 93, 101}; // array must be sorted while using binary search.
        int target = 28;
        int ans = binarySearch(arr, target);
        System.out.println(ans);
    }
        //return the index
    // return -1 if element not found
    static int binarySearch (int[] arr, int target){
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
        return -1;
    }

}
