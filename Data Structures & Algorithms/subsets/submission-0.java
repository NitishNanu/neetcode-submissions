class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        int n = nums.length;

        List<List<Integer>> ans = new ArrayList<>();

        solve(nums, ans, 0, n, new ArrayList<>());
        return ans;
    }

    public void solve(int[] nums, List<List<Integer>> ans, int i, int n,
    List<Integer> res){
        if(i>=n){
            ans.add(new ArrayList<>(res));
            return;
        }

        res.add(nums[i]);
        solve(nums,ans,i+1,n,res);
        res.remove(res.size()-1);
        solve(nums,ans,i+1,n,res);
    }
}
