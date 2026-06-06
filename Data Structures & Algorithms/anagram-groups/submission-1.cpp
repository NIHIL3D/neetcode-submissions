class Solution {
public:
    vector<vector<string>> groupAnagrams(vector<string>& strs) {
        unordered_map<string, vector<string>> mp;
        vector<vector<string>> ans;
        for(string s : strs)
        {
            string hash = s;
            sort(hash.begin(), hash.end());
            mp[hash].push_back(s);
        }

        for (auto it = mp.begin(); it != mp.end(); ++it) 
        {
            ans.push_back(it->second);
        }
        return ans;
    }
};
