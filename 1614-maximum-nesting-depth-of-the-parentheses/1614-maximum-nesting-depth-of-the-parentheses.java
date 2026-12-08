class Solution {
    public int maxDepth(String s) {
        int prevCount=0;
        int currCount=0;
        for(int i=0; i<s.length(); i++){
            if(s.charAt(i) == '('){
                currCount++;
                prevCount = Math.max(currCount, prevCount);
            }else if(s.charAt(i) == ')'){
                currCount--;
            }
            
        }
        return prevCount;
    }
}