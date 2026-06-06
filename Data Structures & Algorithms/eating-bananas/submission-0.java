class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int k = 0, l= 1, r = Arrays.stream(piles).max().getAsInt();        
        
        while(l <= r){
            int mid = (l+r)/2;
            int ih = 0;
            for(int i = 0 ; i < piles.length; i++){
                ih +=  Math.ceil((double) piles[i] / mid);
            }
            if (ih <= h) {
                k = mid;
                r = mid - 1;
            } else {
                l = mid + 1;
            }
            }
            
            return k;
    }
}
