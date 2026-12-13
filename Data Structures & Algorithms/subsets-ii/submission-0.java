class Solution {
    List<List<Integer>>ansList= new ArrayList<>();
     public List<List<Integer>> subsetsWithDup(int[] nums) {

        Arrays.sort(nums);

        boolean[] isTaken = new boolean[nums.length];

        Arrays.fill(isTaken, false);

        helperFunction(nums, 0, new ArrayList<>(), isTaken);

        return ansList;
    }
    
     public void helperFunction(int[] nums, int index, List<Integer> ans, boolean[] isTaken) {

        ansList.add(new ArrayList<>(ans));

        if (index == nums.length) {
            return;
        }

        for (int i = index; i < nums.length; i++) {

            if (isTaken[i] == false) {

                if (i > index && nums[i] == nums[i - 1]) continue;

                isTaken[i] = true;

                ans.add(nums[i]);

                helperFunction(nums, i + 1, ans, isTaken);

                isTaken[i] = false;

                ans.remove(ans.size() - 1);
            }
        }
    }

}
