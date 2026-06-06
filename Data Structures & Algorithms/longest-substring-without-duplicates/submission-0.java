class Solution {
    public int lengthOfLongestSubstring(String s) {
       HashSet<Character> set = new HashSet<Character>();
        int start = 0, maxLength = 0;
        String window = "";
        while(start < s.length()) {
            Character c = s.charAt(start);
            if(!set.contains(c)){
            }
            else{
                Character cc = window.charAt(0);
                while(!cc.equals(c)){
                    set.remove(cc);
                    window = window.substring(1);
                    cc = window.charAt(0);
                }
                window = window.substring(1);
            }
            set.add(c);
            window += c;
            start++;
            maxLength = Math.max(maxLength, set.size());
        }
        return maxLength; 
    }
}
