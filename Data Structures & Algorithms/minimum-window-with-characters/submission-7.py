class Solution:
    def minWindow(self, s: str, t: str) -> str:
        target_freq = Counter(t)
        window_freq = Counter()
        matches = 0
        l = 0
        min_start = -1
        min_length = math.inf

        for r, char in enumerate(s):
            window_freq[char] += 1
            if char in target_freq and window_freq[char] <= target_freq[char]:
                matches += 1
            while matches == len(t):
                window_length = r - l + 1
                if window_length < min_length:
                    min_length = window_length
                    min_start = l
                left_char = s[l]
                if left_char in target_freq and window_freq[left_char] <= target_freq[left_char]:
                    matches -= 1 
                window_freq[left_char] -= 1
                l += 1
            
        return "" if min_start == -1 else s[min_start:min_start+min_length]
