class Solution {
    List<List<Integer>> ans;
    public List<List<Integer>> permute(int[] nums) {
        ans = new ArrayList<>();
        boolean[] vis = new boolean[nums.length];
        solve(nums, nums.length, vis, new ArrayList<>());
        return ans;
    }

    public void solve(int[] nums, int n, boolean[] vis, List<Integer> res){
        if(res.size() == n){
            ans.add(new ArrayList<>(res));
            return;
        }

        for(int i=0;i<n;i++){
            if(!vis[i]){
                res.add(nums[i]);vis[i] = true;
                solve(nums,n,vis,res);
                

                res.remove(res.size()-1);
                vis[i] = false;
            }
        }
    }
}
