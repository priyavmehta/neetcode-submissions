class Solution {
    public int lengthOfLongestSubstring(String s) {
        Map<Character, Integer> map = new HashMap<>();
        int res = 0, prev = 0;

        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            int index = map.getOrDefault(c, -1);
            
            if (index >= 0 && prev <= index) {
                prev = index + 1;
            }
            res = Math.max(res, i - prev + 1);
            // System.out.println(c + " " + index + " " + prev + " " + res);
            map.put(c, i);
        }
        return res;
    }
}
