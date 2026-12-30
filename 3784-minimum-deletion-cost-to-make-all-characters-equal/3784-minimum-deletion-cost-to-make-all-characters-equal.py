from collections import defaultdict
class Solution:
    def minCost(self, s: str, cost: List[int]) -> int:
        total = sum(cost)

        char = defaultdict(int)
        for ch,c in zip(s,cost):
            char[ch] += c
        ans = float('inf')

        for ch in char:
            ans = min(ans,total - char[ch])
        
        return ans