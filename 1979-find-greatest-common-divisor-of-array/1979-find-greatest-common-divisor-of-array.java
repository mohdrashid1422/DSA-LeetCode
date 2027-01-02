class Solution {
    public int findGCD(int[] nums) {
        int ans = 0;
        int max = 0;
        int min = Integer.MAX_VALUE; 
        for(int i=0; i<nums.length; i++){
            if(nums[i] > max){
                max = nums[i];
            }
            if(nums[i] < min){
                min = nums[i];
            }
        }
        for(int i=1; i<=1000; i++){
            if(max % i == 0 && min % i == 0){
                ans = Math.max(i, ans);
            }
        }
        return ans;
    }
}