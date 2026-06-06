class Solution {
    public int singleNumber(int[] nums) {
        int ans = 0;
        HashSet<Integer> set = new HashSet<>();

        for(int num : nums){
            if(set.contains(num)){
                set.remove(num);
            }
            else{
                set.add(num);
            }
        }
        Iterator<Integer> iterator = set.iterator();
        while (iterator.hasNext()) {
            ans = iterator.next();
        }
        return ans;
    }
}