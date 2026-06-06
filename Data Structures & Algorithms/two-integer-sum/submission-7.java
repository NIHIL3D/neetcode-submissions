class Solution {
    public int[] twoSum(int[] nums, int target) {
        Map<Integer, List<Integer>> map = new HashMap<>();
        for(int i = 0; i < nums.length; i++){
            if(!map.containsKey(nums[i])){
                map.put(nums[i], new ArrayList<>());
            }
            map.get(nums[i]).add(i);
        }
        System.out.println(map.toString());
        for(int num : nums){
            int k = target - num;
            if(map.containsKey(k)){
                if(k != num)
                return new int[]{map.get(num).get(0), map.get(k).get(0)};
                if(map.get(num).size()>1)
                return new int[]{map.get(num).get(0), map.get(num).get(1)};
            }
        }
        return new int[]{};
    }
}
