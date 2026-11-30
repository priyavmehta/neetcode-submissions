class Solution {
    public boolean validPalindrome(String s) {
        if (s.length() <= 2) return true;

        int len = s.length();
        int start = 0, end = len - 1, checked = 0;

        while (start <= end) {
            char c = s.charAt(start), e = s.charAt(end);
            if (!(c >= 'A' && c <= 'Z') && !(c >= 'a' && c <= 'z') && !Character.isLetterOrDigit(c)) {
                start++;
                continue;
            }

            if (!(e >= 'A' && e <= 'Z') && !(e >= 'a' && e <= 'z') && !Character.isLetterOrDigit(e)) {
                end--;
                continue;
            }

            if (Character.toLowerCase(s.charAt(start)) != Character.toLowerCase(s.charAt(end))) {
                return isValid(s, start + 1, end) || isValid(s, start, end - 1);
            }

            start++;
            end--;

        }

        return true;
    }

    public boolean isValid(String s, int left, int right) {
        while (left <= right) {
            if (Character.toLowerCase(s.charAt(left)) != Character.toLowerCase(s.charAt(right))) {
                return false;
            }

            left++;
            right--;
        }
        return true;
    }
}