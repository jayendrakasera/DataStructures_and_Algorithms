package BinarySearch_2;

// https://leetcode.com/problems/peak-index-in-a-mountain-array

// peak index in a mountain array
//mountain array (Bitonic array)
public class Q6_Mountain {
    public static void main(String[] args) {

        int[] arr = {0, 1, 3, 5, 6, 4, 3, 2};
        System.out.println("index of peak element is : " + peakIndexOfMountain(arr));
    }

    static int peakIndexOfMountain(int[] arr){
        int start = 0;
        int end = arr.length-1;

        while (start < end){
            int mid = start + (end - start) /2;

            if (arr[mid] > arr[mid + 1]){
                // you are in descending part of array
                // this may be the ans, but look at left
                // this is why end != mid -1;
                end = mid;
            }else {
                // you are in the ascending part of the array.
                start = mid +1; // because we know that mid=1 is greater than mid element.
            }
        }
        // in the end, start == end and pointing to the largest number because of the 2 checks above
        // start and end are always trying to find max element in the above 2 checks
        // hence, when they are pointing to just one element, that is the maximum one, because thats what the checks say.
        // more elaboration : at every point of time for start and end, they have the best possible answer till that time.
        // and if we are saying that only one item is remaining, hence bcz of above line that is the best possible ans.
        return start; // or return end as both are equal.
    }
}
