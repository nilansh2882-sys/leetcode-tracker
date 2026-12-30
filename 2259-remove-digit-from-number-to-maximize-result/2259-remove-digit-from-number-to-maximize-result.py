class Solution:
    def removeDigit(self, number: str, digit: str) -> str:
        for i in range(len(number) - 1):
            if number[i] == digit and number[i + 1] > digit:
                return number[:i] + number[i + 1:]

        idx = number.rfind(digit)
        return number[:idx] + number[idx + 1:]
