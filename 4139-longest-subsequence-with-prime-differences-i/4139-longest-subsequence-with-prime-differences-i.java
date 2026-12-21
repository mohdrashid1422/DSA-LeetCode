class Solution {
    public int longestGoodSubsequence(int[] nums) {
        int n = nums.length; 
        int result = 0;
        for(int i=0; i<n; i++){
            if(n%2 == 0){ 
                result = n/2;
            }else{
                result = (n+1)/2;
            }
        }
        return result;
    }
    
}