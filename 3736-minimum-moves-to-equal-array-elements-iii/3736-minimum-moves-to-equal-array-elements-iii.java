import java.util.*;
class Solution {
    public int minMoves(int[] nums) {
        Arrays.sort(nums);
        int count = 0;
        int n = nums.length;
        for(int i=0; i<n; i++){
            while(nums[i] != nums[n-1]){
                nums[i] = nums[i]+1;
                count++;
            }
        }
        return count;
    }
}