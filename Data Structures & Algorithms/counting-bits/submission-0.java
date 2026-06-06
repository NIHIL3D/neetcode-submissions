class Solution {
    public int[] countBits(int n) {
        int[] res = new int[n+1];
        for(int i = 0; i < n+1; i++){
            int tmp = 0;
            int c = i;
            while(c>0){
                c = c & (c-1);
                tmp++;
            }
            res[i] = tmp;
        }
        return res;
    }
}