class Solution {
    public int findLucky(int[] arr) {
        HashMap<Integer, Integer> freq = new HashMap<>();
        int max = -1; 
        for(int i=0; i<arr.length; i++){
            int count = arr[i];
            freq.put(count, freq.getOrDefault(count, 0)+1);
        }
        for(int i=0; i<arr.length; i++){
            if(arr[i] == freq.get(arr[i])){
                max = Math.max(max, arr[i]);
            }
        }
        return max;
    }
}