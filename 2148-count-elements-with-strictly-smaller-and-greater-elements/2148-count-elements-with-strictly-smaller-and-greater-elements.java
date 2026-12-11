class Solution {
    public int countElements(int[] nums) {
        int count = 0; 
        for(int i=0; i<nums.length; i++){
            boolean small = false;
            boolean large = false;

            for(int j=0; j<nums.length; j++){
                if(nums[i]<nums[j]){
                    large = true;
                }
                if(nums[i]>nums[j]){
                    small = true;
                }
            } 
            if(small && large){
                count++;
            }
        }
        return count;
    }
}