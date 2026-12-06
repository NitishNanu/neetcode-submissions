class Solution {
    List<List<String>> ans;
    public List<List<String>> partition(String s) {
        ans = new ArrayList<>();
        if(s==null || s.length() == 0) return ans;

        solve(s,new ArrayList<>(),0);
        return ans;
    }

    public void solve(String s, List<String> res, int i){
        if(i == s.length()){
            ans.add(new ArrayList<>(res));
            return;
        }

        for(int j=i;j<s.length();j++){
            if(isPalindrome(s,i,j)){
                res.add(s.substring(i,j+1));
                solve(s,res,j+1);
                res.remove(res.size()-1);
            }
        }
    }

    public boolean isPalindrome(String s, int i, int j){
        while(i<j){
            if(s.charAt(i) != s.charAt(j)) return false;
            i++;j--;
        }
        return true;
    }
}
