class Solution {
    public int maxNumberOfBalloons(String text) {
        HashMap<Character, Integer> freq = new HashMap<>();
        int count = 0;
        for(int i=0; i<text.length(); i++){
            char ch = text.charAt(i);
            if(ch == 'b' || ch == 'a' || ch == 'l' || ch == 'o' || ch == 'n'){
                freq.put(ch, freq.getOrDefault(ch, 0)+1);
            }
        }
        int freq_1 = Math.min(freq.getOrDefault('b',0), Math.min(freq.getOrDefault('a',0), freq.getOrDefault('n',0)));
        int freq_two = Math.min(freq.getOrDefault('l', 0), freq.getOrDefault('o', 0));
        count = Math.min(freq_two/2, freq_1);
        return count;


        // TC = O(n)
        // SC = O(1)
    }
}