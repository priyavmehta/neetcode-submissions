class Solution {
    public String mergeAlternately(String word1, String word2) {
        int p1 = 0, p2 = 0, l1 = word1.length(), l2 = word2.length();

        StringBuilder sb = new StringBuilder();
        while (p1 < l1 && p2 < l2) {
            sb.append(word1.charAt(p1));
            sb.append(word2.charAt(p2));

            p1++;
            p2++;
        }

        while (p1 < l1) {
            sb.append(word1.charAt(p1));
            p1++;
        }

        while (p2 < l2) {
            sb.append(word2.charAt(p2));
            p2++;
        }

        return sb.toString();
    }
}