class Solution {
    public List<Integer> findClosestElements(int[] arr, int k, int x) {
        List<Integer> ans = new LinkedList<>();
        
        int start = 0, end = arr.length - 1, index = -1;
        while (start < end) {
            int mid = (end + start) / 2;

            if (arr[mid] == x) {
                index = mid;
                break;
            } else if (arr[mid] < x) {
                start = mid + 1;
            } else {
                end = mid - 1;
            }
        }

        if (index == -1) index = start;
        start = Math.max(0, index - k);
        end = Math.min(arr.length - 1, index + k);
        // System.out.println(index + " " + start + " " + end);

        int left = start;
        while (start <= end) {
            ans.add(arr[start]);
            // System.out.println(start + " " + ans.size());

            if (ans.size() > k) {
                if (x - arr[left] > arr[start] - x) {
                    left++;
                    ans.remove(0);
                } else {
                    ans.remove(ans.size() - 1);
                    return ans;
                }
            }

            start++;
        }

        return ans;
    }
}