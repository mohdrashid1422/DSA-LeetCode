class Solution {
    public boolean validDigit(int n, int x) {
        char[] arr = String.valueOf(n).toCharArray();
        // boolean isValid = true;
        for(int i=0; i<arr.length; i++){
            int digit = arr[i] - '0';
            if(x == (arr[0]-'0')){
                return false;
            }
            if(digit == x){
                return true;
            }
        }
        return false;
    }
}