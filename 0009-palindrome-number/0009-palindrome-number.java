class Solution {
    public boolean isPalindrome(int x) {
        if(x < 0){
            return false;
        }
        int originalNo = x;
        int result = 0;
        while(x != 0){
            
            int rem = x % 10; 
            result = result * 10 + rem;
            x = x / 10;
            
        }
        return originalNo == result;
    }
}