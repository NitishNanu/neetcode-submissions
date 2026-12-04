class Solution {
    List<List<Integer>> ans;
    public List<List<Integer>> combinationSum2(int[] nums, int target) {
        ans = new ArrayList<>();
        Arrays.sort(nums);

        solve(nums, 0, 0, target, new ArrayList<>());
        return ans;
    }

    public void solve(int[] nums, int i, int total, int target, List<Integer> res){
        if(total == target){
            ans.add(new ArrayList<>(res));
            return;
        }
        if(total > target || i>=nums.length) return;

        res.add(nums[i]);
        solve(nums,i+1,total+nums[i],target,res);

        res.remove(res.size()-1);
        while(i+1<nums.length && nums[i] == nums[i+1]) i++;

        solve(nums,i+1,total,target,res);
    }
}
