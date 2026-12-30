class Solution:
    def licenseKeyFormatting(self, s: str, k: int) -> str:
        s = s.replace('-','').upper()
        res = []
        i = len(s)
        while i > 0:
            res.append(s[max(0,i-k):i])
            i-=k
        
        return '-'.join(res[::-1])