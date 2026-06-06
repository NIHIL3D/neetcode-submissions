class Solution {
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> res = new ArrayList<>();
        List<Integer> subSet = new ArrayList<>();
        backtrack(res, subSet, candidates, target, 0);
        return res;
    }

    private void backtrack(List<List<Integer>> res, List<Integer> subSet, int[] candidates, int remain, int start) {
        if(remain == 0){
            res.add(new ArrayList<>(subSet));
            return;
        }
        if(remain < 0){
            return;
        }
        for(int i = start; i < candidates.length; i++){
            subSet.add(candidates[i]);
            backtrack(res, subSet, candidates, remain - candidates[i], i);
            subSet.remove(subSet.size() - 1);
        }
    }
}
