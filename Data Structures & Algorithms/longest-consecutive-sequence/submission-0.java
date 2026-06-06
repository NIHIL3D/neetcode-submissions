class Solution {
    public int longestConsecutive(int[] nums) {
        HashSet<Integer> set = new HashSet<>();
        for (int num : nums) {
            set.add(num);
        }
        int ans = 0;

        for(int num : nums){
            int n = num;
            if(!set.contains(n-1)){
                int pAns = 1;
                while(set.contains(n+1)){
                    pAns++;n++;
                }
                ans = Math.max(ans, pAns);
            }
        }

        return ans;
    }
}