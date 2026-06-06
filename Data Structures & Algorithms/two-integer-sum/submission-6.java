class Solution {
    public int[] twoSum(int[] nums, int target) {
        // int[] ans = new int[2];
        // Map<Integer, List<Integer>> map = new HashMap<>();
        // for(int i = 0; i < nums.length; i++){
        //     int k = target-nums[i];
        //     if(!map.containsKey(k)){
        //         map.put(k, new ArrayList<>());
        //     }
        //     map.get(k).add(i);
        // }
        // System.out.println(map.toString());
        // for(int n : map.keySet()){
        //     if(map.get(n).size()==1){
        //         // List<Integer> list = map.get(n);
        //         return new int[]{map.get(n).get(0), map.get(nums[map.get(n).get(0)]).get(0)};
        //     }
        // }
        // return ans;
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
