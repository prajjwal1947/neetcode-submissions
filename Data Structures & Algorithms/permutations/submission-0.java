class Solution {
    List<List<Integer>> ansList= new ArrayList<>();
    public List<List<Integer>> permute(int[] nums) {
        boolean[] isTaken = new boolean[nums.length];
        Arrays.fill(isTaken, false);
        helperFunction(nums,0,new ArrayList<>(),isTaken);
        return ansList;
    }

    public void helperFunction(int [] nums,int index,List<Integer>ans,boolean [] isTaken){
     if(ans.size()==nums.length){
        ansList.add(new ArrayList<>(ans));
        return;
     }
       for(int i=0;i<nums.length;i++){
        if(isTaken[i]==false){
            ans.add(nums[i]);
            isTaken[i]=true;
            helperFunction(nums,i,ans,isTaken);
            ans.remove(ans.size()-1);
            isTaken[i]=false;
        }
        
       }

       return;

    }
}
