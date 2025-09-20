package easy.blind75.leetcode217;

public class Floor {

    public int findFloor(int[] arr, int x) {
        int start = 0;
        int end = arr.length-1;
        int result = Integer.MIN_VALUE;

        while(start <= end){
            int midIndex = (start + end)/2;
            if (arr[midIndex] == x){
                return arr[midIndex];
            } else if (arr[midIndex] < x) {
                result = midIndex;
                start = midIndex + 1;
            }
            else {
                end = midIndex - 1;
            }
        }
        return result;
    }
}
