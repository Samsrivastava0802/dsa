package easy.blind75.leetcode217;

public class ContainsDuplicate {
    public static void main(String args[]){
        int arr[] = {1,2,3,1};
        System.out.println(containsDuplicate(arr));

    }
    public static boolean containsDuplicate(int[] nums) {
        boolean containsDuplicate = false;
        for(int i = 0; i < nums.length; i++){
            int temp = nums[i];
            for(int j = i + 1; j < nums.length; j++){
                if(temp == nums[j]){
                    containsDuplicate = true;
                    break;
                }
            }
            if(containsDuplicate){
                break;
            }
        }
        return containsDuplicate;
    }
}
