class Solution {
    List<List<Integer>>answer=new ArrayList<>();
    public List<List<Integer>> subsets(int[] nums) {
        answer.add(new ArrayList());
        helperFunction(nums,0,new ArrayList<>());
        return answer;
    }

    public void helperFunction(int [] nums,int index,List<Integer>ans){
            
            for(int i=index;i<nums.length;i++){
                ans.add(nums[i]);
                answer.add(new ArrayList(ans));
                helperFunction(nums,i+1,ans);
                ans.remove(ans.size()-1);
                
            }
        return;
    }

}
