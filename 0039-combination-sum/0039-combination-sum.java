class Solution {
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> temp = new ArrayList<>();
        List<Integer> arr = new ArrayList<>();
        solve(candidates, 0, temp, target, arr);
        return temp;
    }
    Set<List<Integer>> set = new HashSet<>();
    public void solve(int[] candidates, int idx, List<List<Integer>> temp, int target, List<Integer> arr){
        if(idx == candidates.length || target < 0){
            return;
        }
        if(target == 0){
            if(!set.contains(arr)) {
                temp.add(new ArrayList<>(arr));
                set.add(new ArrayList<>(arr));
            } 
            
            return;
        }
        arr.add(candidates[idx]);
        solve(candidates, idx+1, temp, target-candidates[idx], arr);
        solve(candidates, idx, temp, target-candidates[idx], arr);
        arr.remove(arr.size()-1);
        solve(candidates, idx+1, temp, target, arr);
    }
}