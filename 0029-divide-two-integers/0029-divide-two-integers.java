class Solution {
    public int divide(int div1, int div2) {
        if (div1 == Integer.MIN_VALUE && div2 == -1)return Integer.MAX_VALUE;
        boolean neg = (div1<0)^(div2<0);
        long a = Math.abs((long) div1); // long to avoid MIN_VALUE overflow
        long b = Math.abs((long) div2);

        int quotient = 0;
        while (a >= b) {
            int shift = 0;
            while (a >= (b << (shift + 1)))
                shift++;
            quotient += 1 << shift;
            a -= b << shift;
        }
        return neg ? -quotient : quotient;
    }
}