class Solution {
    public boolean checkGoodInteger(int n) {
        int digitSum = 0;
        int sqSum = 0;
        int x = n;
        while(x != 0){
            int rem = x % 10;
            digitSum += rem;
            sqSum = sqSum + (rem * rem);
            x /= 10;

        }
        return (sqSum - digitSum >= 50)? true : false;
    }
}