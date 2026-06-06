class Solution {
    public int[] productExceptSelf(int[] nums) {
        int[] answer = new int[nums.length];
        int[] prefixProd = new int[nums.length];
        int[] suffixProd = new int[nums.length];
        int prod = 1;
        for(int i = 0; i < nums.length; i++){
            prod *= nums[i];
            prefixProd[i] = prod;
        }
        prod = 1;
        for(int i = nums.length - 1; i >= 0;  i--){
            prod *= nums[i];
            suffixProd[i] = prod;
        }
        for(int i = 0; i < nums.length; i++){
            int p = i < 1 ? 1 : prefixProd[i-1];
            int s = i >= nums.length - 1 ? 1 : suffixProd[i+1];
            answer[i] = s*p;
        }
        return answer;
    }
}