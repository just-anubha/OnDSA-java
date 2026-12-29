class Solution {
    public int divide(int dividend, int divisor) {

        if(dividend == Integer.MIN_VALUE && divisor == -1)
            return Integer.MAX_VALUE;

        long n = Math.abs((long)dividend);
        long d = Math.abs((long)divisor);

        int ans = 0;

        while(n >= d) {
            long temp = d;
            int cnt = 1;

            while(n >= (temp << 1)) {
                temp = temp << 1;
                cnt = cnt << 1;
            }

            n = n - temp;
            ans = ans + cnt;
        }

        if((dividend < 0) ^ (divisor < 0))
            return -ans;

        return ans;
    }
}