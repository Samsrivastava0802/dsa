package easy.blind75.leetcode217;

public class fan {

    public int findTarget(int arr[], int target){

        int start = 0;
        int end = arr.length-1;
        while (start <= end){
            int midIndex = (start + end)/2;
            if (arr[midIndex] == target)
                return midIndex;

            if (arr[midIndex - 1] == target)
                return midIndex-1;

            if (midIndex + 1 <= arr.length){
                if (arr[midIndex + 1] == target)
                    return midIndex + 1;
            }


            else if (arr[midIndex] < target) {
                start = midIndex + 1;
            }
            else {
                end = midIndex -1;
            }
        }

        return -1;
    }

}
