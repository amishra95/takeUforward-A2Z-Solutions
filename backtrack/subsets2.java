class Solution {
    public List<List<Integer>> subsetsWithDup(int[] nums) {

        Arrays.sort(nums);

    List<List<Integer>> list = new ArrayList<>();
    backtrack(nums, list, 0, new ArrayList<>());
    return list;
   


    }

    public void backtrack(int[] nums, List<List<Integer>> list, int start, List<Integer> arr){
        //Backtracking base case
       list.add(new ArrayList<>(arr));

       for(int i = start; i < nums.length; i++){
        if(i > start && nums[i] == nums[i-1]) continue;
        arr.add(nums[i]);
        backtrack(nums, list, i+1, arr);
        arr.remove(arr.size()-1);
        
       }
      
      
        

        
    }
}
