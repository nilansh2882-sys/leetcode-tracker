class Solution:
    def maskPII(self, s:str) -> str:
    # Email address
        if "@" in s:
            name, domain = s.split("@")

            name = name.lower()
            domain = domain.lower()

            return name[0] + "*****" + name[-1] + "@" + domain
        else:
            digits = ""
            for ch in s:
                if ch.isdigit():
                    digits += ch
            local = digits[-10:]
            country_code_length = len(digits) - 10

            result = "***-***-" + local[-4:]

            if country_code_length > 0:
                result = "+" + "*" * country_code_length + "-" + result

            return result