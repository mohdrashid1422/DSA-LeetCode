class Solution {
    public int digitFrequencyScore(int n) {
        // int freq[] = new int[1000];
        // int x = n;
        // while(x != 0){
        //     int rem = x % 10;
        //     freq[rem]++;
        //     x /= 10;
        // }
        // int sum = 0; 
        // for(int i=0; i<freq.length; i++){
        //     sum += i * freq[i];
        // }
        // return sum;

        int sum = 0; 
        while(n != 0){
            sum = sum + (n%10);
            n/= 10;
        }
        return sum;
    }
}