class Solution {
    public int firstUniqueEven(int[] nums) {
        HashMap<Integer, Integer> freq = new HashMap<>();
        for(int i=0; i<nums.length; i++){
            int count = nums[i];
            freq.put(count, freq.getOrDefault(count, 0) + 1);
        }
        for(int i=0; i<nums.length; i++){
            if(freq.get(nums[i]) == 1){
                if(nums[i] % 2 == 0){
                    return nums[i];
                }
            }
        }
        return -1;
    }
}