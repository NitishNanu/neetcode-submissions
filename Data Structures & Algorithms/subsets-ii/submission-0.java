class Solution {
    Set<List<Integer>> ans;
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        Arrays.sort(nums);
        ans = new HashSet<>();
        solve(nums,0,nums.length,new ArrayList<>());
        return new ArrayList<>(ans);
    }

    public void solve(int[] nums, int i, int n, List<Integer> res){
        if(i>=n){
            ans.add(new ArrayList<>(res));
            return;
        }
        res.add(nums[i]);
        solve(nums, i+1, n, res);

        res.remove(res.size()-1);
        while(i+1<n && nums[i] == nums[i+1]) i++;
        solve(nums, i+1, n, res);
    }
}
