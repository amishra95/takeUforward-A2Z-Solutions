class Solution {
    public List<Integer> subsetSums(int[] nums) {
    
        List<Integer> list = new ArrayList<>();
        backtrack(nums, list, 0, 0);
        return list;
     
    
    }

    public void backtrack(int[] nums, List<Integer> list, int i, int sum){
      if(i == nums.length){
        list.add(sum);
        return;
      }
        backtrack(nums, list, i+1, sum + nums[i]);
        backtrack(nums, list, i+1, sum);
        
        
    }
}
