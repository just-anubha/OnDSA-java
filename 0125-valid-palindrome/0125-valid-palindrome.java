class Solution {

    private boolean isAlphaNumeric(char ch) {
        return Character.isLetterOrDigit(ch);
    }

    private char toLowerCase(char ch) {
        return Character.toLowerCase(ch);
    }

    public boolean isPalindrome(String s) {

        int left = 0;
        int right = s.length() - 1;

        while(left < right) {

            while(left < right && !isAlphaNumeric(s.charAt(left))) {
                left++;
            }

            while(left < right && !isAlphaNumeric(s.charAt(right))) {
                right--;
            }

            if(toLowerCase(s.charAt(left)) != toLowerCase(s.charAt(right))) {
                return false;
            }

            left++;
            right--;
        }

        return true;
    }
}