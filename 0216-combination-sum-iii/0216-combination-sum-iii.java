class Solution {
    public List<List<Integer>> combinationSum3(int k, int n) {
        List<List<Integer>> ans = new ArrayList<>(); // store final output
        List<Integer> subset = new ArrayList<>(); // store everyStep subset

        solve(1, k, n, 0, subset, ans);
        return ans;
    }
    public void solve(int num, int k, int n, int sum, List<Integer> subset, List<List<Integer>> ans){
        //Base case
        if(subset.size() == k){
            if(sum == n){
                ans.add(new ArrayList<>(subset));
            }
            return;
        }
        if(num > 9 || sum > n){
            return;
        }
        //pick curr num
        subset.add(num);
        solve(num+1, k, n, sum+num, subset, ans);
        subset.remove(subset.size()-1); // backtracking
        solve(num+1, k, n, sum, subset, ans); // not pick curr num

    }
    // TC = O(2^9 * k)
    // Sc = O(k)
}