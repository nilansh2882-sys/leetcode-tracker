class Solution:
    def fullJustify(self, words: List[str], maxWidth: int) -> List[str]:
        res = []
        i = 0
        n = len(words)
        while i<n:
            line = len(words[i])
            j = i+1
            while j<n and line + 1 + len(words[j]) <= maxWidth:
                line += 1+ len(words[j])
                j+=1

            num = j-i
            line = ''
            if j == n or num == 1:
                line = " ".join(words[i:j])
                line += " "* (maxWidth-len(line))
            else:
                total = sum(len(word) for word in words[i:j])
                spaces = maxWidth - total
                gaps = num - 1

                each_s = spaces// gaps 
                extra = spaces % gaps
                for k in range(gaps):
                    line += words[i + k]
                    line += " "*(each_s + (1 if k < extra else 0))
                line += words[j-1]
            res.append(line)
            i = j
        return res