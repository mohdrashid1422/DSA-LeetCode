class Solution {
    public int differenceOfSum(int[] nums) {
        int ans = 0;
        int x = 0;
        int y = 0;
        for(int i=0; i<nums.length; i++){
            x = x + nums[i];
        }
        for(int i=0; i<nums.length; i++){
            int num = nums[i];
                while(num != 0){
                    int rem = num % 10;
                    y = y + rem;
                    num = num/10;
                }
            
        }
        ans = Math.abs(x-y);
        return ans;
        
    }
}