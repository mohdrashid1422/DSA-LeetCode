class Solution {
    public boolean isMiddleElementUnique(int[] nums) {
        HashMap<Integer, Integer> freq = new HashMap<>();
        for(int i=0; i<nums.length; i++){
            int count = nums[i];
            freq.put(count, freq.getOrDefault(count, 0)+1);
        }
        for(int i=0; i<nums.length; i++){
            int low=0;
            int high=nums.length-1;
            int mid = low + (high-low)/2;
            if(freq.get(nums[mid]) == 1){
                return true;
            }
        }
        return false;
    }
}