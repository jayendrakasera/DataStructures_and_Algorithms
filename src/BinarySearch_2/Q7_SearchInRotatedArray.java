package BinarySearch_2;
//https://leetcode.com/problems/search-in-rotated-sorted-array/
public class Q7_SearchInRotatedArray {
    public static void main(String[] args) {
        int[] arr = {4,5,6,7,0,1,2};
        System.out.println(findPivot(arr));
    }

    static int search(int[] arr , int target) {
        int pivot = findPivot(arr);

        //if you did not find a pivot it means the array is not rotated.
        if (pivot == 1) {
            //just do normal binary search
            return binarySearch(arr, target, 0 ,arr.length-1);
        }
        // if pivot is found, you have to find 2 ascending sorted arrays
        if(arr[pivot] == target){
            return pivot;
        }
        if (target>= arr[0]){
            return binarySearch(arr, target, 0, pivot-1);
        }
        return binarySearch(arr, target, pivot+1, arr.length-1);

    }
        static int binarySearch(int[] arr, int target, int start, int end){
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
    static int findPivot(int[] arr){
        int start =0;
        int end = arr.length -1;

        while (start<= end){
            int mid = start + (end - start)/2;

            //case 1 & 2;
            if (mid < end && arr[mid] > arr[mid +1]){
                return mid;
            } if (mid > start && arr[mid] < arr[mid -1]) {
                return mid -1;
            }
            //case3
            if (arr[mid]<=arr[start]){
                end = mid -1;
            }else{
                start= mid +1;
            }

        }
        return -1;
    }
}
