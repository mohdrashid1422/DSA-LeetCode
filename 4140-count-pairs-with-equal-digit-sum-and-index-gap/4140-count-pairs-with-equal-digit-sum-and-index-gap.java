class Solution {
    public long countPairs(int[] nums, int d) {
        // long count = 0;
        // for(int i=0; i<nums.length; i++){
        //     for(int j=i; j<nums.length; j++){
        //         if(j-i >= d){ // return true then call digitSum
        //             if(digitSum(nums[i]) == digitSum(nums[j])){
        //                 count++;
        //             }
        //         }
        //     }
        // }
        // return count;

        int n = nums.length;
        long count = 0;
        int[] map = new int[256]; 

        for (int j = 0; j < n; j++) {
            int i = j - d;
            if (i >= 0) {
                map[digitSum(nums[i])]++;  
            }
            if (j >= d) {
                count += map[digitSum(nums[j])];
            }
        }
        return count;
    }
    public int digitSum(int num ){
        int sum = 0; 
        while(num > 0){
            int rem = num % 10;
            sum = sum + rem; 
            num = num / 10;
        }
        return sum;
    }
}