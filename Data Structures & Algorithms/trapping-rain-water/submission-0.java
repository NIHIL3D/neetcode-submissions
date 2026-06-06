class Solution {
    public int trap(int[] height) {
        int[] maxLList = new int[height.length];
        int[] maxRList = new int[height.length];
        int[] minLR = new int[height.length];
        int maxL = 0, maxR = 0, ans = 0;

        for(int i = 0; i < height.length; i++){
            maxLList[i] = maxL;
            maxL = Math.max(maxL, height[i]);
        }
        for(int i = height.length-1; i >= 0; i--){
            maxRList[i] = maxR;
            maxR = Math.max(maxR, height[i]);
        }
        for(int i = 0; i < height.length; i++){
            int tmp = Math.min(maxLList[i],  maxRList[i]) - height[i];
            ans += tmp > 0? tmp : 0;
        }
        return ans;
    }
}