package easy.blind75.leetcode217;

import java.util.HashMap;

public class Approach2 {
    public static void main(String args[]){
        int arr[] = {1,2,3,4,2};
        System.out.println(containsDuplicate(arr));
       // System.out.println(countNumbers(arr));

    }
    private static boolean containsDuplicate(int arr[]){
        HashMap<Integer, Integer> hen = new HashMap();
        boolean containsDuplicate = false;
        for(int i = 0; i < arr.length;i++){
            if(hen.containsKey(arr[i])){
                containsDuplicate = true;
                break;
            }
            else{
                hen.put(arr[i],1);
            }
        }
        return  containsDuplicate;
    }
    private static HashMap<Integer, Integer> countNumbers(int arr[]){
        HashMap<Integer, Integer> hm = new HashMap<>();
        for(int i = 0; i< arr.length;i++){
            if(hm.containsKey(arr[i])){
                hm.put(arr[i], hm.get(arr[i]) + 1);
            }
            else {
                hm.put(arr[i], 1);
            }
        }
        return hm ;
    }
}
