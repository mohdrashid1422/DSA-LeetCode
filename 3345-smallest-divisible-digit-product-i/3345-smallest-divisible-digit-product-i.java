class Solution {
    public int smallestNumber(int n, int t) {
        while(true){
        int result = 1;
        int x = n;
        while(x != 0){
            int rem = x % 10;
            result = result * rem;
            x = x / 10;
        }
        if(result % t == 0){
            return n;
        }
        n++;
        }
    }
}