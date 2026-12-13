class Solution {
    List<List<Integer>>ansList= new ArrayList<>();
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
      Arrays.sort(candidates);
     helperFunction(candidates,target,0,new ArrayList<>());
     return ansList;
    }


    public void  helperFunction(int [] candidates,int target,int index,List<Integer>ans){
      if(target==0){
         ansList.add(new ArrayList<>(ans));
      }
      
      for(int i=index;i<candidates.length;i++){
        if(candidates[i]>target)break;
         if(i>index && candidates[i]==candidates[i-1])continue;
         ans.add(candidates[i]);
         helperFunction(candidates,target-candidates[i],i+1,ans);
         ans.remove(ans.size()-1);
      }

      return ;
    }
}
