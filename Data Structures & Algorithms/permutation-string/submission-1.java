class Solution {
    public boolean checkInclusion(String s1, String s2) {
        Map<Character, Integer> map = new HashMap<>();

        for (int i = 0; i < s1.length(); i++) {
            map.put(s1.charAt(i), map.getOrDefault(s1.charAt(i), 0) + 1);
        }

        int l = 0;
        Map<Character, Integer> lookup;
        while (l < s2.length()) {
            // System.out.println("Checking for l outside: " + l);
            if (map.containsKey(s2.charAt(l))) {
                lookup = new HashMap<>(map);
                int r = l;

                // System.out.println("Checking for l: " + l);
                while (r < s2.length() && r >= l) 
                {
                    // System.out.println("Checking for l: " + l + " and r: "  + r);
                    if (lookup.containsKey(s2.charAt(r))) {
                        int count = lookup.get(s2.charAt(r));
                        if (count == 1) lookup.remove(s2.charAt(r));
                        else lookup.put(s2.charAt(r), count -= 1);
                        if (lookup.size() == 0) return true;
                        r++;
                    } else if (map.containsKey(s2.charAt(r))) {
                        lookup.put(s2.charAt(l), lookup.getOrDefault(s2.charAt(l), 0) + 1);
                        l++;
                    } else {
                        l = r - 1;
                        break;
                    }
                }
                l++;
            } else l++;
        }

        return false;
    }
}
