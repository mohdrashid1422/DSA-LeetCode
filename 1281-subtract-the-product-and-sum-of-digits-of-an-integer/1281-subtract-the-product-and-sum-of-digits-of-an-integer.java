class Solution {
    public int subtractProductAndSum(int n) {
        int prod = 1;
        int sum = 0; 
        int result = 0;
        int x = n;
        while(x != 0){
            int rem = x % 10;
            sum = sum + rem;
            prod = prod * rem;
            x = x / 10;
        }
        result = prod - sum;
        return result;
    }
}