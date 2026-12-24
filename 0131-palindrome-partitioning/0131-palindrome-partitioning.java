class Solution {
    public List<List<String>> partition(String s) {
        List<List<String>> ans = new ArrayList<>();
        List<String> list = new ArrayList<>();
        solve(0, s, ans, list);
        return ans;
    }
    public void solve(int index, String s, List<List<String>> ans, List<String> list){
        if(index == s.length()){
            ans.add(new ArrayList<>(list));
            return;
        }
        for(int i=index; i<s.length(); i++){
            if(isPalindrome(s, index, i)){ // check palindrome
                list.add(s.substring(index, i+1)); // i+1 bcz 0 based indexing in string curr string not included that's why i+1
                solve(i+1, s, ans, list); // next iteration
                list.remove(list.size()-1); // backtracking
            }
        }
    }
    // palindrome or not 
    public boolean isPalindrome(String s, int start, int end){
        while(start <= end){
            if(s.charAt(start++) != s.charAt(end--)){
                return false;
            }
        }
        return true; 
    }
    // TC = O(2^n * n) - partition * palindrome check
    // SC = O(n) - temporary list
}