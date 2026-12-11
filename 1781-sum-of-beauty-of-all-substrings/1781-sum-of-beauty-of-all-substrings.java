class Solution {
    public int beautySum(String s) {
        int sum = 0;
        for(int i=0; i<s.length(); i++){
            HashMap<Character, Integer> freq = new HashMap<>();
            for(int j=i; j<s.length(); j++){
                char ch = s.charAt(j);
                freq.put(ch, freq.getOrDefault(ch, 0)+1);
                sum = sum + beauty(freq);
            }
            
            
        }
        return sum;
    }
    public int beauty(HashMap<Character, Integer> freq){
        
        int max = Integer.MIN_VALUE;
        int min = Integer.MAX_VALUE;
        
        for(Map.Entry<Character, Integer> map : freq.entrySet()){
            max = Math.max(max, map.getValue());
            min = Math.min(min, map.getValue());
        }
        return max-min;

        // TC = O(n^2)
        // SC = O(1)
    }
}