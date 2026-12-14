
class Solution {
    public int myAtoi(String s) {

        int i = 0;
        int sign = 1;
        long num = 0;

        // Step 1: Skip leading spaces
        while(i < s.length() && s.charAt(i) == ' ') {
            i++;
        }

        // Step 2: Check sign
        if(i < s.length() && s.charAt(i) == '-') {
            sign = -1;
            i++;
        }
        else if(i < s.length() && s.charAt(i) == '+') {
            sign = 1;
            i++;
        }

        // Step 3: Read digits
        while(i < s.length() &&
              s.charAt(i) >= '0' &&
              s.charAt(i) <= '9') {

            int digit = s.charAt(i) - '0';

            num = num * 10 + digit;

            // Step 4: Check overflow
            if(num > Integer.MAX_VALUE) {
                if(sign == 1) {
                    return Integer.MAX_VALUE;
                }
                else {
                    return Integer.MIN_VALUE;
                }
            }

            i++;
        }

        return (int)(num * sign);
    }
}
