class Solution {
    public int countDigits(int num) {
        char[] arr = String.valueOf(num).toCharArray();
        int count = 0;
        for(int i=0; i<arr.length; i++){
            int digit = arr[i] - '0'; // using integer value instead of ascii value;
            if(num % digit == 0){
                count++;
            }
        }
        return count;
    }
}