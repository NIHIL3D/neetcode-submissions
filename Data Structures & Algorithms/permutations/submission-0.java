class Solution {
    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> res = new ArrayList<>();
        res.add(new ArrayList<>());
        
        for(int n = 0; n < nums.length; n++){
            List<List<Integer>> perList = new ArrayList<>();
            for(List<Integer> p : res){
                for(int i = 0; i <= p.size(); i++){
                    List<Integer> pCopy = new ArrayList<>(p);
                    pCopy.add(i, nums[n]);
                    perList.add(pCopy);
                }
            }
            res = perList;
        }

        return res;
    }
}
