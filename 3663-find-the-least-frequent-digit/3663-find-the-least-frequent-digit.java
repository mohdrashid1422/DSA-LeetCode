import java.util.*;
class Solution {
    public int getLeastFrequentDigit(int n) {
        char[] digits = String.valueOf(n).toCharArray();
        HashMap<Integer, Integer> map = new HashMap<>();
        for(int i=0; i<digits.length; i++){
            int num = digits[i]-'0';
            map.put(num, map.getOrDefault(num, 0)+1);
        }
        int min = Integer.MAX_VALUE;
        int ans = Integer.MAX_VALUE;
        for(int i=0; i<digits.length; i++){
            int num = digits[i]-'0';
            int freq = map.get(num);
            if(freq < min){
                min = freq;
                ans = num;
            }
            else if(freq == min){
                ans = Math.min(ans, num);
            }
        }
        return ans;
        
    }
}