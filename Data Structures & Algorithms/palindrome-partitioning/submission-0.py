class Solution:
    def partition(self, s: str) -> List[List[str]]:
        res = []
        part = []
        def isPalindrome(l,r):
            while l<r:
                if s[l] != s[r]:
                    return False
                l +=1
                r -= 1
            return True
        def dfs(l):
            if l >= len(s):
                res.append(part.copy())
                return
            for r in range(l, len(s)):
                if isPalindrome(l,r):
                    part.append(s[l:r+1])
                    dfs(r+1)
                    part.pop()
        dfs(0)
        return res
                