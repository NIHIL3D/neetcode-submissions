class Solution {
public:
    vector<vector<string>> groupAnagrams(vector<string>& strs) {
        unordered_map<int, vector<string>> mp;
        vector<vector<string>> ans;
        int hash = 0;
        for(string s : strs)
        {
            for(char c : s)
            {
                hash += static_cast<int>(c);
            }
            mp[hash].push_back(s);
            hash = 0;
        }

        for (auto it = mp.begin(); it != mp.end(); ++it) 
        {
            ans.push_back(it->second);
        }
        return ans;
    }
};
