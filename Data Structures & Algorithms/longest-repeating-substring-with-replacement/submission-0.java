class Solution {
    public int characterReplacement(String s, int k) {
        int l = 0, r = 0, w = 0, ans = -1;
        Map<Character, Integer> map = new HashMap<>();
        map.put(s.charAt(0), 1);
        while(r < s.length()){
            int maxF = Collections.max(map.values());
            w = r - l + 1;
            if(w - maxF <= k){
                ans = Math.max(ans, w);
                r++;
                if(r < s.length()){
                    map.put(s.charAt(r), map.getOrDefault(s.charAt(r), 0) + 1);
                }
            }
            else {
                map.put(s.charAt(l), map.get(s.charAt(l)) - 1);
                l++;
            }
        } 
        return ans;
    }
}
