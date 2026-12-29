class Solution {
    public int characterReplacement(String s, int k) {
        int former = 0, max = 0, maxlen = 0;
        Map<Character, Integer> map = new HashMap<>();

        for (int latter = 0; latter < s.length(); latter++) {
            char c = s.charAt(latter);
            map.put(c, map.getOrDefault(c, 0) + 1);
            max = Math.max(max, map.get(c));
            int diff = latter - former + 1 - max;

            if (diff > k) {
                while (diff > k) {
                    map.put(s.charAt(former), map.get(s.charAt(former)) - 1);
                    former++;
                    diff = latter - former + 1 - max;
                }
            }

            maxlen = Math.max(maxlen, latter - former + 1);
        }

        return maxlen;
    }
}
