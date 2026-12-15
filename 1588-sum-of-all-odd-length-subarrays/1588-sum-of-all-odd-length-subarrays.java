
class Solution {
    public int sumOddLengthSubarrays(int[] arr) {
        int totalSum = 0;

        for(int i = 1; i <= arr.length; i++) {
            if(i % 2 != 0) {
                for(int j = 0; j <= arr.length-i; j++) {
                    int currSum = 0;

                    for(int k = j; k < j+i; k++) {
                        currSum += arr[k];
                    }

                    totalSum += currSum;
                }
            }
        }

        return totalSum;
    }
}
