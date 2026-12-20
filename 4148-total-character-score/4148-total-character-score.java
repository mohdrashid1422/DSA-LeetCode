class Solution {
    public int calculateScore(String word, String chars, int[] limits) {
        int count = 0; 
        HashMap<Character, Integer> freq = new HashMap<>();
        for(int i=0; i<word.length(); i++){
            char ch = word.charAt(i);
            for(int j=0; j<chars.length(); j++){
                if(ch == chars.charAt(j)){
                    freq.put(ch, freq.getOrDefault(ch, 0)+1);
                        if(freq.get(ch) <= limits[j]){
                            count ++;
                        }
                    
                }
            }
        }
        return count;
    }
}