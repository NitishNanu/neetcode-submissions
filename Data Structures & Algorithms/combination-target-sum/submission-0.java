class Solution {
    public List<List<Integer>> combinationSum(int[] nums, int target) {
        List<List<Integer>> ans = new ArrayList<>();
        solve(nums,0,target,ans,new ArrayList<>());

        return ans;
    }

    public void solve(int[] nums, int i, int target, List<List<Integer>> ans,
    List<Integer> res){
        if(target == 0){
            ans.add(new ArrayList<>(res));
            return;
        }
        if(target < 0 || i>=nums.length) return;

        res.add(nums[i]);
        solve(nums,i,target-nums[i],ans,res);
        res.remove(res.size()-1);
        solve(nums,i+1,target,ans,res);
    }
}
