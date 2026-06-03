package BinarySearch_2;
// https://leetcode.com/problems/find-smallest-letter-greater-than-target/description/
public class Q3_SmallestLetter {
    public static void main(String[] args) {
        char[] letters = {'c', 'f', 'j'};
        char target = 'c';
        char ans = nextGreatestLetter(letters, target);
        System.out.println(ans);

    }
    static char nextGreatestLetter(char[] letters, char target) {
        int start =0;
        int end = letters.length-1;

        while (start <= end){
            //find the middle element
            //    int mid = (start + end)/2; // this may exceed the int range
            int mid = start + (end - start) / 2; // mid element found here

            if (target< letters[mid]){
                end = mid -1; // end is shifted here.
            }
            else{
                start = mid +1; // start is shifted here.
            }
            }
        return letters[start % letters.length];
    }
}

