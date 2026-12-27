class Solution {
    public int smallestAbsent(int[] nums) {
        int sum = 0; 
        int n = nums.length; 
        float avg = 0;
        int ans = 0;
        for(int i=0; i<n; i++){
            sum += nums[i];
        }
        avg = (float)sum / n;
        int j=1; 
        while(true){
            if(j>avg){
                boolean found = false;
                for(int i=0; i<n; i++){
                    if(nums[i] == j){
                        found = true;
                        break;
                    }
                }
                if(!found){
                return j;
                }
            }
            j++;
            
        }
        
    }
}