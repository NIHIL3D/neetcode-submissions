class Solution:

    def encode(self, strs: List[str]) -> str:
        encoded = ''
        for s in strs : 
            encoded += f"{len(s)}-{s}"
        return encoded
            

    def decode(self, s: str) -> List[str]:
        decoded = []
        i = 0
        while i < len(s):
            count = ''
            while s[i] != '-':
                count += s[i]
                i += 1
            word = s[i+1:i+int(count)+1]
            decoded.append(word)
            i += int(count)+1
        return decoded