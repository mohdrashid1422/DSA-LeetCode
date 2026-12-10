import java.util.*;
class Solution {
    public int sumOfUnique(int[] nums) {
        HashMap<Integer, Integer> freq = new HashMap<>();
        int sum = 0;
        for(int i=0; i<nums.length; i++){
            int number = nums[i];
            freq.put(number, freq.getOrDefault(number,0)+1);
        }
        for(int i=0; i<nums.length; i++){
            if(freq.get(nums[i]) == 1){
                sum += nums[i];
            }
        }
        return sum;
    }
}