class Solution {
    public int countOperations(int num1, int num2) {
        int count = 0; 
        int x = num1, y = num2;
        while(x != 0 && y != 0){
            if(x >= y){
                x = x - y;
                count++;
            }else{
                y = y - x;
                count++;
            }
        }
        return count;
    }
}