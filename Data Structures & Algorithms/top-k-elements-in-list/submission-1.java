class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        int[] ans = new int[k];
        Map<Integer, Integer> countMap = new HashMap<>();
        for(int n : nums){
            countMap.put(n, countMap.getOrDefault(n, 0)+1);
        }
        List<Integer>[] countArray = new List[nums.length + 1];
        countMap.forEach((key, value) -> {
            if(countArray[value] == null){
                countArray[value] = new ArrayList<>();
            }
            countArray[value].add(key);
        });
        System.out.println(Arrays.toString(countArray));
        for(int i = nums.length; i >= 1; i--){
            if(countArray[i]!=null){
                for(int n : countArray[i]){
                    ans[k-1] = n;
                    k--;
                    if(k==0)
                        break;
                }
            }
            if(k==0)
                break;
        }
        return ans;
    }
}
