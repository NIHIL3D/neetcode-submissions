class Solution {
    public boolean checkInclusion(String s1, String s2) {
        if (s1.length() > s2.length()) {
            return false;
        }
        int[] s1Array = new int[26];
        int[] s2Array = new int[26];
        for(int i = 0; i < s1.length(); i++){
            s1Array[s1.charAt(i) - 'a']++;
            s2Array[s2.charAt(i) - 'a']++;
        }
        int matches = 0;
        for(int i = 0; i < 26; i++){
            if(s1Array[i] == s2Array[i]){
                matches++;
            }
        }
        int l = 0;
        for(int r = s1.length(); r < s2.length(); r++){
            if(matches == 26){
                return true;
            }
            int index = s2.charAt(r) - 'a';
            s2Array[index]++;
            if(s1Array[index] == s2Array[index]){
                matches++;
            }
            else if (s2Array[index] - s1Array[index] == 1){
                matches--;
            }
            index = s2.charAt(l) - 'a';
            s2Array[index]--;
            if(s1Array[index] == s2Array[index]){
                matches++;
            }
            else if (s2Array[index] - s1Array[index] == -1){
                matches--;
            }
            l++;
        }
        return matches == 26;
    }
}
