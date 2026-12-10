class Solution {
     List<List<Integer>>ans= new ArrayList<>();
    public List<List<Integer>> combinationSum(int[] nums, int target) {
        helperFunction(nums,0,target,new ArrayList<>());
        return ans;
    }

     public void helperFunction(int[] nums, int index, int target,
            List<Integer> include) {

        if (target == 0) {
            ans.add(new ArrayList<>(include));
            return;
        }

        for (int i = index; i < nums.length; i++) {

            if(target<0){
                 helperFunction(nums, i+1, target, include);
                 return;
            }

            target = target - nums[i];
            include.add(nums[i]);

            helperFunction(nums, i, target, include);

            target = target + nums[i];
            include.remove(include.size() - 1);
        }
    }
}
