class Solution:
    def lengthOfLastWord(self, s: str) -> int:
        sub = s.split()[-1]
        return len(sub)