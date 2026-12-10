class Solution {
    public int myAtoi(String s) {
        long result = 0;
        int i=0;
        int n=s.length();
        int max = Integer.MAX_VALUE;
        int min = Integer.MIN_VALUE; 
        while(i<n && s.charAt(i) == ' '){
            i++;
        }
        int sign = 1;
        if(i<n && (s.charAt(i) == '-' || s.charAt(i) == '+')){
            sign = (s.charAt(i) == '-') ? -1 : 1;   
            i++;             
        }
        for(; i<n; i++){
            int currResult = s.charAt(i) - '0';
            if(currResult >= 0 && currResult <= 9){
                result = result*10 + currResult;
                if (sign * result <= min) {
                    return min;
                }
                if (sign * result >= max) {
                    return max;
                }
            } 
            else{
                break; 
            }    

        }
           
        
        return (int)(sign*result);
    }
}