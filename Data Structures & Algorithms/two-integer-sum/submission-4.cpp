class Solution {
public:
    vector<int> twoSum(vector<int>& nums, int target) {
        vector<int> ans;
        unordered_map<int, int> hashmap;
        for(int i=0; i<nums.size(); i++)
        {
            if (hashmap.find(target - nums[i]) == hashmap.end()) 
            {
                hashmap[nums[i]] = i;
            } 
            else 
            {
                ans.push_back(hashmap[target - nums[i]]);
                ans.push_back(i);
                return ans;
            }
        }        
    }
};
