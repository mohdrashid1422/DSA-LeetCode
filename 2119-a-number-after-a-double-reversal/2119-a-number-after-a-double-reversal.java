class Solution {
    public boolean isSameAfterReversals(int num) {
        int originalValue = num;
        int x = num;
        int rev = 0;
        int y = rev;
        int doubleRev = 0;
        while(x != 0){
            int rem = x % 10; 
            rev = (rev * 10) + rem;
            x /= 10;
            y = rev;
        }
        while(y != 0){
            int rem = y % 10;
            doubleRev = (doubleRev * 10) + rem;
            y /= 10;
        }
        return (doubleRev == originalValue) ? true : false;
    }
}