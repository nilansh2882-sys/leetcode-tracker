class Solution:
    def isFascinating(self, n: int) -> bool:
        s = str(n) + str(n * 2) + str(n * 3)

        if len(s) != 9:
            return False

        digits = set(s)

        return digits == set("123456789")
