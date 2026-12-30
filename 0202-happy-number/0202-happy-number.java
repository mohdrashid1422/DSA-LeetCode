class Solution {
    public boolean isHappy(int n){
        int sum = 0;
        while(sum != 1 && sum != 4){
            sum = 0;
            while(n != 0){
                int rem = n % 10; 
                sum = sum + (rem * rem);
                n = n / 10;
            }
            n = sum;
        }
       
        return (sum == 1) ? true : false;
        
    }
}