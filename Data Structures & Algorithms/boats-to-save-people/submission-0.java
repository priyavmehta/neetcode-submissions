class Solution {
    public int numRescueBoats(int[] people, int limit) {
        Arrays.sort(people);

        int start = 0, end = people.length - 1, ans = 0;

        while (end >= start) {
            if (start == end) {
                ans++;
                end--;
            }
            else if (people[end] == limit || people[end] + people[start] > limit) {
                ans++;
                end--;
            } else {
                ans++;
                end--;
                start++;
            }
        }

        return ans;
    }
}