class Solution {
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        Arrays.sort(candidates);
        List<List<Integer>> list = new ArrayList<>();
        backtrack(candidates, list, 0, target, new ArrayList<>());
        return list;
    }

    public void backtrack(int[] candidates, List<List<Integer>> list, int start, int remaining, List<Integer> curr) {
        if (remaining == 0) {
            list.add(new ArrayList<>(curr));
            return;
        }

        for (int i = start; i < candidates.length; i++) {
            if (candidates[i] > remaining) break; // sorted, so the rest are too big

            curr.add(candidates[i]);                                         // choose
            backtrack(candidates, list, i, remaining - candidates[i], curr); // explore
            curr.remove(curr.size() - 1);                                    // undo
        }
    }
}
